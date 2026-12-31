package com.alpharip.staffmod.prototypes.alphadailychallenges;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/** Coordinates daily selection, progress, and local history. */
public final class DailyChallengeService {
    private static final int DAILY_COUNT = 3;
    private final DailyChallengeClock clock;
    private final DailyChallengeGenerator generator;
    private final DailyChallengeCatalog catalog;
    private final DailyChallengeHistory history;
    private LocalDate loadedDate;
    private DailyChallengeDay currentDay;

    public DailyChallengeService(DailyChallengeClock clock, DailyChallengeGenerator generator,
                                 DailyChallengeCatalog catalog, DailyChallengeHistory history) {
        this.clock = DailyChallengeValidator.require(clock, "clock");
        this.generator = DailyChallengeValidator.require(generator, "generator");
        this.catalog = DailyChallengeValidator.require(catalog, "catalog");
        this.history = DailyChallengeValidator.require(history, "history");
    }
    public synchronized DailyChallengeDay getToday() {
        LocalDate today = clock.today();
        if (currentDay == null || !today.equals(loadedDate)) load(today);
        return currentDay;
    }
    private void load(LocalDate date) {
        List<DailyChallenge> selected = generator.generate(date, catalog.all(), DAILY_COUNT);
        List<DailyChallengeProgress> progress = new ArrayList<DailyChallengeProgress>();
        for (DailyChallenge challenge : selected) {
            DailyChallengeProgress item = new DailyChallengeProgress(challenge, date);
            if (history.getCompleted(date).contains(challenge.getId())) item.addProgress(challenge.getTarget());
            progress.add(item);
        }
        loadedDate = date;
        currentDay = new DailyChallengeDay(date, progress);
    }
    public synchronized boolean addProgress(String challengeId, int amount) {
        for (DailyChallengeProgress item : getToday().getChallenges()) {
            if (item.getChallenge().getId().equals(challengeId)) {
                boolean wasComplete = item.isCompleted();
                item.addProgress(amount);
                if (!wasComplete && item.isCompleted()) history.record(item.getDate(), challengeId);
                return true;
            }
        }
        return false;
    }
    public synchronized DailyChallengeHistory getHistory() { return history; }
    public synchronized void refreshDate() { currentDay = null; getToday(); }
}
