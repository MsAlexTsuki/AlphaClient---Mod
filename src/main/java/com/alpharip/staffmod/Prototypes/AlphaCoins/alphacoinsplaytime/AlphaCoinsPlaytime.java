package com.alpharip.staffmod.AlphaCoins.alphacoinsplaytime;

import com.alpharip.staffmod.AlphaCoins.engine.PlaytimeRewardEngine;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Compatibility facade for the existing Forge tick adapter and reward-status consumers.
 * All reward calculation and wallet credits are delegated to the new AlphaCoins engine.
 */
public final class AlphaCoinsPlaytime {
    private final PlaytimeRewardEngine engine;

    public AlphaCoinsPlaytime(File configDirectory) {
        if (configDirectory == null) throw new IllegalArgumentException("Config directory is required.");
        engine = new PlaytimeRewardEngine(configDirectory);
    }

    public synchronized boolean activateProfile(String profileId) {
        return engine.activateProfile(profileId);
    }

    public synchronized boolean recordActivePlaytime(long elapsedMillis) {
        return engine.recordActiveMillis(elapsedMillis);
    }

    public synchronized List<PlaytimeRewardStatus> getRewardStatuses() {
        if (!engine.isLoaded()) return Collections.emptyList();
        long total = engine.getTotalActiveMillis();
        List<PlaytimeRewardStatus> result = new ArrayList<PlaytimeRewardStatus>();
        for (PlaytimeRewardDefinition definition : PlaytimeRewardDefinition.getAll()) {
            long threshold = definition.getThresholdMillis();
            if (definition.isRecurring()) {
                long intervals = total / threshold;
                long progress = total % threshold;
                boolean earned = definition == PlaytimeRewardDefinition.DAILY
                        ? engine.getDailyIntervalsAwarded() >= intervals
                        : engine.getTenDayIntervalsAwarded() >= intervals;
                result.add(new PlaytimeRewardStatus(definition, progress, threshold - progress,
                        intervals, intervals > 0L && earned));
            } else {
                long progress = Math.min(total, threshold);
                result.add(new PlaytimeRewardStatus(definition, progress,
                        Math.max(0L, threshold - total), 0L,
                        engine.isMilestoneClaimed(threshold / (24L * 60L * 60L * 1000L))));
            }
        }
        return Collections.unmodifiableList(result);
    }

    public synchronized long getTotalPlaytimeMillis() { return engine.getTotalActiveMillis(); }
    public synchronized String getActiveProfileId() { return engine.getActiveProfileId(); }
    public synchronized boolean isLoaded() { return engine.isLoaded(); }
    public synchronized boolean wasLastSaveSuccessful() { return engine.wasLastSaveSuccessful(); }
    public synchronized void save() { engine.save(); }
}
