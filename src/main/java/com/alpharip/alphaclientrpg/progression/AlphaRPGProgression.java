package com.alpharip.alphaclientrpg.progression;

import net.minecraft.client.Minecraft;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Properties;

/** Persistent, class-neutral RPG progression data. */
public final class AlphaRPGProgression {
    private static final String DIRECTORY_NAME = "AlphaClientRPG";
    private static final String FILE_NAME = "progression.properties";
    private static final long BASE_XP_REQUIREMENT = 100L;

    private int level = 1;
    private long experience;
    private int availableStatPoints;
    private final Map<String, Integer> stats = new HashMap<String, Integer>();

    private AlphaRPGProgression() {
    }

    public static AlphaRPGProgression load() {
        AlphaRPGProgression progression = new AlphaRPGProgression();
        File file = getSaveFile();
        if (!file.isFile()) return progression;

        Properties properties = new Properties();
        try (FileInputStream input = new FileInputStream(file)) {
            properties.load(input);
            progression.level = Math.max(1, parseInt(properties, "level", 1));
            progression.experience = Math.max(0L, parseLong(properties, "experience", 0L));
            progression.availableStatPoints =
                    Math.max(0, parseInt(properties, "availableStatPoints", 0));
            for (String key : properties.stringPropertyNames()) {
                if (key.startsWith("stat.")) {
                    String name = key.substring("stat.".length());
                    if (!name.isEmpty()) {
                        progression.stats.put(name, Math.max(0, parseInt(properties, key, 0)));
                    }
                }
            }
        } catch (IOException ignored) {
            // Keep safe defaults if the local save cannot be read.
        }
        return progression;
    }

    /**
     * @param amount XP to award
     * @param statPointsPerLevel free points granted for each level gained
     * @param automaticGrowth stat increases applied on every level-up
     * @return number of levels gained
     */
    public int addExperience(long amount, int statPointsPerLevel,
                             Map<String, Integer> automaticGrowth) {
        if (amount <= 0L) return 0;
        experience += amount;
        int gained = 0;
        while (experience >= getXpForNextLevel()) {
            experience -= getXpForNextLevel();
            level++;
            availableStatPoints += Math.max(0, statPointsPerLevel);
            applyAutomaticGrowth(automaticGrowth);
            gained++;
        }
        save();
        return gained;
    }

    /** Applies automatic stat increases supplied by a future class ruleset. */
    public void applyAutomaticGrowth(Map<String, Integer> growth) {
        if (growth == null) return;
        for (Map.Entry<String, Integer> entry : growth.entrySet()) {
            String name = entry.getKey();
            Integer increase = entry.getValue();
            if (name != null && !name.trim().isEmpty() && increase != null && increase > 0) {
                Integer current = stats.get(name);
                stats.put(name, (current == null ? 0 : current) + increase);
            }
        }
    }

    /** Spends available points on a named, data-driven stat. */
    public boolean allocateStatPoints(String statName, int amount) {
        if (statName == null || statName.trim().isEmpty()
                || amount <= 0 || amount > availableStatPoints) return false;
        Integer current = stats.get(statName);
        stats.put(statName, (current == null ? 0 : current) + amount);
        availableStatPoints -= amount;
        save();
        return true;
    }

    public long getXpForNextLevel() { return BASE_XP_REQUIREMENT * level; }
    public int getLevel() { return level; }
    public long getExperience() { return experience; }
    public int getAvailableStatPoints() { return availableStatPoints; }
    public Map<String, Integer> getStats() { return Collections.unmodifiableMap(stats); }

    public boolean save() {
        File file = getSaveFile();
        File directory = file.getParentFile();
        if (!directory.exists() && !directory.mkdirs()) return false;

        Properties properties = new Properties();
        properties.setProperty("level", Integer.toString(level));
        properties.setProperty("experience", Long.toString(experience));
        properties.setProperty("availableStatPoints", Integer.toString(availableStatPoints));
        for (Map.Entry<String, Integer> entry : stats.entrySet()) {
            properties.setProperty("stat." + entry.getKey(), Integer.toString(entry.getValue()));
        }
        try (FileOutputStream output = new FileOutputStream(file)) {
            properties.store(output, "AlphaClient RPG progression");
            return true;
        } catch (IOException ignored) {
            return false;
        }
    }

    private static File getSaveFile() {
        File minecraftDirectory = Minecraft.getMinecraft().mcDataDir;
        return new File(new File(minecraftDirectory, "config/" + DIRECTORY_NAME), FILE_NAME);
    }

    private static int parseInt(Properties p, String key, int fallback) {
        try { return Integer.parseInt(p.getProperty(key, Integer.toString(fallback))); }
        catch (NumberFormatException ignored) { return fallback; }
    }

    private static long parseLong(Properties p, String key, long fallback) {
        try { return Long.parseLong(p.getProperty(key, Long.toString(fallback))); }
        catch (NumberFormatException ignored) { return fallback; }
    }
}
