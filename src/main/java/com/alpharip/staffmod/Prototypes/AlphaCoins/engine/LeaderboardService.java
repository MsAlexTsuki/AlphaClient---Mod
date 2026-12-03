package com.alpharip.staffmod.AlphaCoins.engine;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Properties;

/** Local leaderboard projection. It ranks profiles recorded on this installation only. */
public final class LeaderboardService {
    private final File directory;
    private String profileId;

    public LeaderboardService(File configDirectory) {
        if (configDirectory == null) throw new IllegalArgumentException("Config directory is required.");
        directory = new File(configDirectory, "alphacoins/leaderboards");
    }

    public synchronized void activateProfile(String profile) {
        if (profile == null || profile.trim().isEmpty()) throw new IllegalArgumentException("Profile is required.");
        profileId = profile.trim();
    }

    public synchronized boolean record(ChallengePeriod period, String periodKey, long earned) {
        return record(period, periodKey, earned, null);
    }

    /** Idempotent score update, tied to the wallet transaction that produced the reward. */
    public synchronized boolean record(ChallengePeriod period, String periodKey, long earned, String transactionKey) {
        if (profileId == null || period == null || periodKey == null || earned <= 0L) return false;
        Properties data = loadCurrent();
        if (transactionKey != null && Boolean.parseBoolean(data.getProperty("processed." + safeKey(transactionKey), "false"))) {
            return true;
        }
        String key = "score." + period.name() + "." + periodKey;
        long old = parse(data.getProperty(key), 0L);
        if (earned > Long.MAX_VALUE - old) return false;
        data.setProperty("profile.id", profileId);
        data.setProperty(key, String.valueOf(old + earned));
        if (transactionKey != null) data.setProperty("processed." + safeKey(transactionKey), "true");
        return saveCurrent(data);
    }

    public synchronized long getEarned(ChallengePeriod period, String periodKey) {
        if (profileId == null || period == null || periodKey == null) return 0L;
        return parse(loadCurrent().getProperty("score." + period.name() + "." + periodKey), 0L);
    }

    /** Daily, weekly, monthly and lifetime rankings across profiles stored on this device. */
    public synchronized List<Entry> getLeaderboard(ChallengePeriod period, String periodKey) {
        if (period == null || periodKey == null || !directory.isDirectory()) return Collections.emptyList();
        File[] files = directory.listFiles();
        if (files == null) return Collections.emptyList();
        String key = "score." + period.name() + "." + periodKey;
        List<Entry> entries = new ArrayList<Entry>();
        for (File file : files) {
            if (!file.isFile() || !file.getName().endsWith(".properties")) continue;
            Properties p = load(file);
            String name = p.getProperty("profile.id");
            long score = parse(p.getProperty(key), 0L);
            if (name != null && score > 0L) entries.add(new Entry(name, score));
        }
        Collections.sort(entries, new Comparator<Entry>() {
            public int compare(Entry a, Entry b) {
                int scoreOrder = Long.compare(b.score, a.score);
                return scoreOrder != 0 ? scoreOrder : a.profileId.compareToIgnoreCase(b.profileId);
            }
        });
        return Collections.unmodifiableList(entries);
    }

    private Properties loadCurrent() { return profileId == null ? new Properties()
            : load(new File(directory, safeFileName(profileId) + ".properties")); }

    private Properties load(File file) {
        Properties p = new Properties();
        if (!file.isFile()) return p;
        try (FileInputStream in = new FileInputStream(file)) { p.load(in); }
        catch (IOException ignored) { }
        return p;
    }

    private boolean saveCurrent(Properties p) {
        File file = new File(directory, safeFileName(profileId) + ".properties");
        File parent = file.getParentFile();
        if (!parent.exists() && !parent.mkdirs() && !parent.isDirectory()) return false;
        File temp = new File(parent, file.getName() + ".tmp");
        try (FileOutputStream out = new FileOutputStream(temp)) { p.store(out, "AlphaCoins leaderboard totals"); }
        catch (IOException e) { temp.delete(); return false; }
        try { Files.move(temp.toPath(), file.toPath(), StandardCopyOption.REPLACE_EXISTING); return true; }
        catch (IOException e) { temp.delete(); return false; }
    }

    private static String safeFileName(String value) { return value.replaceAll("[^A-Za-z0-9._-]", "_"); }
    private static String safeKey(String value) {\n        return java.util.Base64.getUrlEncoder().withoutPadding().encodeToString(value.getBytes(java.nio.charset.StandardCharsets.UTF_8));\n    }
    private static long parse(String value, long fallback) {
        try { return value == null ? fallback : Math.max(0L, Long.parseLong(value)); }
        catch (RuntimeException e) { return fallback; }
    }

    public static final class Entry {
        private final String profileId;
        private final long score;
        Entry(String profileId, long score) { this.profileId = profileId; this.score = score; }
        public String getProfileId() { return profileId; }
        public long getScore() { return score; }
    }
}
