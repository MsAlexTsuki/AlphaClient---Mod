package com.alpharip.staffmod.AlphaCoins.AlphaCoinsDailyChallenges;

import com.alpharip.staffmod.AlphaCoins.CORE.AlphaCoinsCore;
import com.alpharip.staffmod.AlphaCoins.engine.ChallengeEngine;
import com.alpharip.staffmod.AlphaCoins.engine.ChallengePeriod;
import com.alpharip.staffmod.AlphaCoins.engine.ChallengeProgress;
import com.alpharip.staffmod.AlphaCoins.engine.ChallengePeriodClock;
import com.alpharip.staffmod.AlphaCoins.engine.ChallengeDefinition;
import com.alpharip.staffmod.AlphaCoins.engine.LeaderboardService;
import com.alpharip.staffmod.AlphaCoins.engine.TimedChallengeCatalog;
import java.io.File;
import java.time.ZonedDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Compatibility facade for the existing Daily Challenges GUI and command handler.
 * All challenge periods are delegated to the period-aware ChallengeEngine.
 */
public final class DailyChallengeManager {
    private final File configDirectory;
    private final ChallengeEngine engine;
    private final AlphaCoinsCore coinsCore = AlphaCoinsCore.getInstance();
    private String activeProfileId;
    private boolean loaded;

    public DailyChallengeManager(File configDirectory) {
        if (configDirectory == null) throw new IllegalArgumentException("Config directory is required.");
        this.configDirectory = configDirectory;
        this.engine = new ChallengeEngine(configDirectory);
        TimedChallengeCatalog.register(engine);
    }

    public synchronized void activateProfile(String profileId) {
        if (profileId == null || profileId.trim().isEmpty()) return;
        String normalized = profileId.trim();
        if (loaded && normalized.equals(activeProfileId)) return;
        if (loaded) {
            save();
            if (!wasLastSaveSuccessful()) return;
        }
        File legacyFile = new File(new File(configDirectory, "daily-challenges"), safeFileName(normalized) + ".properties");
        coinsCore.activateProfile(normalized, configDirectory, legacyFile);
        if (!coinsCore.isLoaded() || !normalized.equals(coinsCore.getActiveProfileId())) return;
        if (!engine.activateProfile(normalized)) return;
        activeProfileId = normalized;
        loaded = true;
    }

    public synchronized List<DailyChallengeProgress> getChallenges() {
        if (!loaded) return Collections.emptyList();
        List<DailyChallengeProgress> result = new ArrayList<DailyChallengeProgress>();
        List<DailyChallengeDefinition> today'sDefinitions =
                DailyChallengeCatalog.forDate(ZonedDateTime.now(ChallengePeriodClock.ZONE).toLocalDate());
        for (ChallengeProgress current : engine.getChallenges(ChallengePeriod.DAILY)) {
            DailyChallengeDefinition definition = findDefinition(today'sDefinitions, current.getDefinition().getId());
            if (definition == null) continue;
            DailyChallengeProgress view = new DailyChallengeProgress(definition);
            long progress = current.getProgress();
            view.restore((int) Math.min(Integer.MAX_VALUE, progress), current.isClaimed());
            result.add(view);
        }
        return Collections.unmodifiableList(result);
    }

    public synchronized void registerChallenge(ChallengeDefinition definition) {
        engine.register(definition);
    }

    public synchronized List<ChallengeProgress> getChallenges(ChallengePeriod period) {
        if (!loaded || period == null || period == ChallengePeriod.LIFETIME) return Collections.emptyList();
        return engine.getChallenges(period);
    }

    public synchronized boolean claim(ChallengePeriod period, String challengeId) {
        return loaded && engine.claim(period, challengeId);
    }

    public synchronized String getPeriodKey(ChallengePeriod period) {
        return period == null ? null : new ChallengePeriodClock().key(
                period, ZonedDateTime.now(ChallengePeriodClock.ZONE));
    }

    public synchronized ZonedDateTime getNextReset(ChallengePeriod period) {
        return period == null || period == ChallengePeriod.LIFETIME ? null
                : new ChallengePeriodClock().nextReset(period, ZonedDateTime.now(ChallengePeriodClock.ZONE));
    }

    public synchronized List<LeaderboardService.Entry> getLeaderboard(ChallengePeriod period) {
        if (!loaded || period == null) return Collections.emptyList();
        String key = period == ChallengePeriod.LIFETIME ? "lifetime" : getPeriodKey(period);
        return new LeaderboardService(configDirectory).getLeaderboard(period, key);
    }

    public long getCoinBalance() { return coinsCore.getService().getBalance(); }

    public synchronized boolean record(ChallengeMetric metric, int amount) {
        if (!loaded || metric == null || amount <= 0) return false;
        return engine.record(metric.name(), amount, ZonedDateTime.now(ChallengePeriodClock.ZONE));
    }

    public synchronized boolean claim(String challengeId) {
        return loaded && engine.claim(ChallengePeriod.DAILY, challengeId);
    }

    public synchronized boolean spendCoins(long amount, String reason) {
        return loaded && coinsCore.getService().spendCoins(amount, reason);
    }

    public synchronized String getActiveProfileId() { return activeProfileId; }
    public synchronized boolean isLoaded() { return loaded && engine.isLoaded(); }
    public synchronized boolean wasLastSaveSuccessful() {
        return engine.wasLastSaveSuccessful() && coinsCore.wasLastSaveSuccessful();
    }

    public synchronized void save() {
        if (!loaded) return;
        engine.save();
        coinsCore.save();
    }

    private static DailyChallengeDefinition findDefinition(List<DailyChallengeDefinition> definitions, String id) {
        for (DailyChallengeDefinition definition : definitions) {
            if (definition.getId().equals(id)) return definition;
        }
        return null;
    }

    private static String safeFileName(String value) {
        return value.replaceAll("[^A-Za-z0-9._-]", "_");
    }
}
