package com.alpharip.staffmod.AlphaCoins.engine;

import com.alpharip.staffmod.AlphaCoins.CORE.AlphaCoinsCore;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.util.Properties;

/**
 * Active-playtime reward progression. Uses the shared wallet and stable reward keys.
 * Durations are active in-world time, not elapsed calendar time.
 */
public final class PlaytimeRewardEngine {
    private static final long DAY = 24L * 60L * 60L * 1000L;
    private static final long TEN_DAYS = 10L * DAY;
    private final File directory;
    private final AlphaCoinsCore coins = AlphaCoinsCore.getInstance();
    private final LeaderboardService leaderboards;
    private final ChallengePeriodClock periodClock = new ChallengePeriodClock();
    private String profileId;
    private File file;
    private long totalMillis;
    private long dailyPaid;
    private long tenDayPaid;
    private boolean loaded;
    private boolean lastSaveSuccessful = true;

    public PlaytimeRewardEngine(File configDirectory) {
        if (configDirectory == null) throw new IllegalArgumentException("Config directory is required.");
        directory = new File(configDirectory, "alphacoins/playtime-v2");
        leaderboards = new LeaderboardService(configDirectory);
    }

    public synchronized boolean activateProfile(String profile) {
        if (profile == null || profile.trim().isEmpty()) return false;
        if (loaded && !save()) return false;
        profileId = profile.trim();
        leaderboards.activateProfile(profileId);
        file = new File(directory, safe(profileId) + ".properties");
        Properties p = read();
        totalMillis = parse(p.getProperty("totalMillis"), 0L);
        dailyPaid = parse(p.getProperty("dailyPaid"), 0L);
        tenDayPaid = parse(p.getProperty("tenDayPaid"), 0L);
        loaded = true;
        return save();
    }

    public synchronized boolean recordActiveMillis(long elapsedMillis) {
        if (!loaded || elapsedMillis <= 0L) return false;
        totalMillis = elapsedMillis > Long.MAX_VALUE - totalMillis ? Long.MAX_VALUE : totalMillis + elapsedMillis;
        if (!save()) return false;
        return processRewards();
    }

    public synchronized long getTotalActiveMillis() { return totalMillis; }
    public synchronized String getActiveProfileId() { return profileId; }
    public synchronized boolean isLoaded() { return loaded; }
    public synchronized boolean wasLastSaveSuccessful() { return lastSaveSuccessful; }
    public synchronized long getDailyProgressMillis() { return totalMillis % DAY; }
    public synchronized long getDailyIntervalsAwarded() { return dailyPaid; }
    public synchronized long getTenDayIntervalsAwarded() { return tenDayPaid; }
    public synchronized boolean isMilestoneClaimed(long days) {
        return Boolean.parseBoolean(read().getProperty("milestone." + days, "false"));
    }
    public synchronized long getTenDayProgressMillis() { return totalMillis % TEN_DAYS; }

    private boolean processRewards() {
        long dailyDue = totalMillis / DAY;
        while (dailyPaid < dailyDue) {
            if (!credit("playtime:daily:" + profileId + ":" + (dailyPaid + 1L), 5L, "Every 24 hours of active playtime")) return false;
            dailyPaid++;
            if (!save()) return false;
        }
        long tenDayDue = totalMillis / TEN_DAYS;
        while (tenDayPaid < tenDayDue) {
            if (!credit("playtime:ten-day:" + profileId + ":" + (tenDayPaid + 1L), 50L, "Every 10 days of active playtime")) return false;
            tenDayPaid++;
            if (!save()) return false;
        }
        long[][] milestones = {{30L,100L},{90L,300L},{180L,800L},{270L,1200L},{365L,2400L}};
        for (long[] milestone : milestones) {
            String marker = "milestone." + milestone[0];
            Properties p = read();
            if (totalMillis >= milestone[0] * DAY && !Boolean.parseBoolean(p.getProperty(marker, "false"))) {
                if (!credit("playtime:milestone:" + profileId + ":" + milestone[0], milestone[1],
                        "Active playtime milestone: " + milestone[0] + " days")) return false;
                p.setProperty(marker, "true");
                if (!write(p)) return false;
            }
        }
        return true;
    }

    private boolean credit(String key, long amount, String reason) {
        if (!coins.getService().addCoins(amount, "Playtime reward: " + reason, key)) return false;
        java.time.ZonedDateTime now = java.time.ZonedDateTime.now(ChallengePeriodClock.ZONE);
        String daily = periodClock.key(ChallengePeriod.DAILY, now);
        String weekly = periodClock.key(ChallengePeriod.WEEKLY, now);
        String monthly = periodClock.key(ChallengePeriod.MONTHLY, now);
        return leaderboards.record(ChallengePeriod.DAILY, daily, amount, key + ":daily")
                && leaderboards.record(ChallengePeriod.WEEKLY, weekly, amount, key + ":weekly")
                && leaderboards.record(ChallengePeriod.MONTHLY, monthly, amount, key + ":monthly")
                && leaderboards.record(ChallengePeriod.LIFETIME, "lifetime", amount, key + ":lifetime");
    }

    private Properties read() {
        Properties p = new Properties();
        if (file != null && file.isFile()) {
            try (FileInputStream in = new FileInputStream(file)) { p.load(in); }
            catch (IOException ignored) { }
        }
        return p;
    }

    public synchronized boolean save() {
        Properties p = read();
        p.setProperty("version", "2");
        p.setProperty("totalMillis", String.valueOf(totalMillis));
        p.setProperty("dailyPaid", String.valueOf(dailyPaid));
        p.setProperty("tenDayPaid", String.valueOf(tenDayPaid));
        return write(p);
    }

    private boolean write(Properties p) {
        File parent = file.getParentFile();
        if (!parent.exists() && !parent.mkdirs() && !parent.isDirectory()) return false;
        File temp = new File(parent, file.getName() + ".tmp");
        try (FileOutputStream out = new FileOutputStream(temp)) { p.store(out, "AlphaCoins playtime rewards"); }
        catch (IOException e) { temp.delete(); return false; }
        try { Files.move(temp.toPath(), file.toPath(), StandardCopyOption.REPLACE_EXISTING); return true; }
        catch (IOException e) { temp.delete(); return false; }
    }

    private static String safe(String value) { return value.replaceAll("[^A-Za-z0-9._-]", "_"); }
    private static long parse(String value, long fallback) {
        try { return value == null ? fallback : Math.max(0L, Long.parseLong(value)); }
        catch (RuntimeException e) { return fallback; }
    }
}
