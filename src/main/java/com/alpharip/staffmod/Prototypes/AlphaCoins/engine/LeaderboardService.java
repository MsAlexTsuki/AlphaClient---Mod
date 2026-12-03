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

/**
 * Local leaderboard projection for challenge/reward activity. Cross-device and global rankings
 * require a later authoritative account backend; this prototype deliberately does not fake one.
 */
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
        if (profileId == null || period == null || periodKey == null || earned <= 0L) return false;
        Properties data = load();
        String key = period.name() + "." + periodKey;
        long old = parse(data.getProperty(key), 0L);
        if (earned > Long.MAX_VALUE - old) return false;
        data.setProperty(key, String.valueOf(old + earned));
        return save(data);
    }

    public synchronized long getEarned(ChallengePeriod period, String periodKey) {
        if (profileId == null || period == null || periodKey == null) return 0L;
        return parse(load().getProperty(period.name() + "." + periodKey), 0L);
    }

    /** Returns the current local profile's score; a global ranked list is intentionally not fabricated. */
    public synchronized List<Entry> getLocalSnapshot(ChallengePeriod period, String periodKey) {
        if (period == null || periodKey == null || profileId == null) return Collections.emptyList();
        List<Entry> entries = new ArrayList<Entry>();
        entries.add(new Entry(profileId, getEarned(period, periodKey)));
        Collections.sort(entries, new Comparator<Entry>() {
            public int compare(Entry a, Entry b) { return Long.compare(b.score, a.score); }
        });
        return Collections.unmodifiableList(entries);
    }

    private Properties load() {
        Properties p = new Properties();
        File file = file();
        if (!file.isFile()) return p;
        try (FileInputStream in = new FileInputStream(file)) { p.load(in); }
        catch (IOException ignored) { }
        return p;
    }

    private boolean save(Properties p) {
        File file = file();
        File parent = file.getParentFile();
        if (!parent.exists() && !parent.mkdirs() && !parent.isDirectory()) return false;
        File temp = new File(parent, file.getName() + ".tmp");
        try (FileOutputStream out = new FileOutputStream(temp)) { p.store(out, "AlphaCoins leaderboard totals"); }
        catch (IOException e) { temp.delete(); return false; }
        try { Files.move(temp.toPath(), file.toPath(), StandardCopyOption.REPLACE_EXISTING); return true; }
        catch (IOException e) { temp.delete(); return false; }
    }

    private File file() { return new File(directory, profileId.replaceAll("[^A-Za-z0-9._-]", "_") + ".properties"); }
    private static long parse(String value, long fallback) {
        try { return value == null ? fallback : Long.parseLong(value); }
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
