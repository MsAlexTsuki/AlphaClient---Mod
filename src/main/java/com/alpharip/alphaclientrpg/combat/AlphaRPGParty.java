package com.alpharip.alphaclientrpg.combat;

import net.minecraft.client.Minecraft;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Properties;

/**
 * Persistent story-recruited party roster. The player is always slot one;
 * companions can only be added through the story recruitment entry point.
 */
public final class AlphaRPGParty {
    public static final int MAX_PARTY_SIZE = 4;
    private static final String DIRECTORY_NAME = "AlphaClientRPG";
    private static final String FILE_NAME = "party.properties";

    private final List<AlphaRPGPartyMember> members = new ArrayList<AlphaRPGPartyMember>();

    private AlphaRPGParty() {
    }

    public static AlphaRPGParty load(int playerLevel) {
        AlphaRPGParty party = new AlphaRPGParty();
        int safeLevel = Math.max(1, playerLevel);
        party.members.add(new AlphaRPGPartyMember("player", "YOU", "Player",
                100 + safeLevel * 10, 100, 12 + safeLevel * 2, 10, 10));

        File file = getSaveFile();
        if (!file.isFile()) return party;

        Properties properties = new Properties();
        try (FileInputStream input = new FileInputStream(file)) {
            properties.load(input);
            int count = Math.min(MAX_PARTY_SIZE - 1,
                    Math.max(0, parseInt(properties, "member.count", 0)));
            for (int i = 0; i < count; i++) {
                String prefix = "member." + i + ".";
                String id = properties.getProperty(prefix + "id", "");
                String name = properties.getProperty(prefix + "name", "");
                String characterClass = properties.getProperty(prefix + "class", "Unknown");
                int hp = parseInt(properties, prefix + "hp", 1);
                int mp = parseInt(properties, prefix + "mp", 0);
                int attack = parseInt(properties, prefix + "attack", 0);
                int magic = parseInt(properties, prefix + "magic", 0);
                int speed = parseInt(properties, prefix + "speed", 0);
                try {
                    if (!"player".equals(id)) {
                        party.members.add(new AlphaRPGPartyMember(id, name, characterClass,
                                hp, mp, attack, magic, speed));
                    }
                } catch (IllegalArgumentException ignored) {
                    // Ignore invalid or obsolete saved companion entries.
                }
            }
        } catch (IOException ignored) {
            // Keep the player-only party if the local save cannot be read.
        }
        return party;
    }

    /** Creates a player-plus-companions party without reading or changing the saved roster. */
    public static AlphaRPGParty loadForStoryBattle(int playerLevel,
                                                   AlphaRPGPartyMember... companions) {
        AlphaRPGParty party = new AlphaRPGParty();
        int safeLevel = Math.max(1, playerLevel);
        party.members.add(new AlphaRPGPartyMember("player", "YOU", "Player",
                100 + safeLevel * 10, 100, 12 + safeLevel * 2, 10, 10));
        if (companions != null) {
            for (AlphaRPGPartyMember companion : companions) {
                if (companion != null) party.addTemporaryMember(companion);
            }
        }
        return party;
    }

    /**
     * Called by a story branch after the player chooses this character.
     * There is deliberately no general-purpose party editor.
     */
    public boolean recruitFromStory(AlphaRPGPartyMember candidate) {
        if (candidate == null || "player".equals(candidate.getId())
                || members.size() >= MAX_PARTY_SIZE) return false;
        for (AlphaRPGPartyMember member : members) {
            if (member.getId().equals(candidate.getId())) return false;
        }
        members.add(candidate);
        if (save()) return true;
        members.remove(candidate);
        return false;
    }

    /** Adds a companion for one battle only; this does not alter the saved roster. */
    public boolean addTemporaryMember(AlphaRPGPartyMember candidate) {
        if (candidate == null || "player".equals(candidate.getId())
                || members.size() >= MAX_PARTY_SIZE) return false;
        for (AlphaRPGPartyMember member : members) {
            if (member.getId().equals(candidate.getId())) return false;
        }
        members.add(candidate);
        return true;
    }

    public List<AlphaRPGPartyMember> getMembers() {
        return Collections.unmodifiableList(members);
    }

    public int size() { return members.size(); }

    public boolean save() {
        File file = getSaveFile();
        File directory = file.getParentFile();
        if (!directory.exists() && !directory.mkdirs()) return false;

        Properties properties = new Properties();
        int savedCount = 0;
        for (AlphaRPGPartyMember member : members) {
            if ("player".equals(member.getId())) continue;
            String prefix = "member." + savedCount + ".";
            properties.setProperty(prefix + "id", member.getId());
            properties.setProperty(prefix + "name", member.getName());
            properties.setProperty(prefix + "class", member.getCharacterClass());
            properties.setProperty(prefix + "hp", Integer.toString(member.getMaxHp()));
            properties.setProperty(prefix + "mp", Integer.toString(member.getMaxMp()));
            properties.setProperty(prefix + "attack", Integer.toString(member.getAttack()));
            properties.setProperty(prefix + "magic", Integer.toString(member.getMagic()));
            properties.setProperty(prefix + "speed", Integer.toString(member.getSpeed()));
            savedCount++;
        }
        properties.setProperty("member.count", Integer.toString(savedCount));
        try (FileOutputStream output = new FileOutputStream(file)) {
            properties.store(output, "AlphaClient RPG story-recruited party");
            return true;
        } catch (IOException ignored) {
            return false;
        }
    }

    private static File getSaveFile() {
        File minecraftDirectory = Minecraft.getMinecraft().mcDataDir;
        return new File(new File(minecraftDirectory, "config/" + DIRECTORY_NAME), FILE_NAME);
    }

    private static int parseInt(Properties properties, String key, int fallback) {
        try {
            return Integer.parseInt(properties.getProperty(key, Integer.toString(fallback)));
        } catch (NumberFormatException ignored) {
            return fallback;
        }
    }
}
