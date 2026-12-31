package com.alpharip.staffmod.prototypes.bowaccuracytracker;

public final class BowAccuracyGuiModel {
    private final BowAccuracyService service;

    public BowAccuracyGuiModel(BowAccuracyService service) {
        if (service == null) throw new IllegalArgumentException("service must not be null");
        this.service = service;
    }

    public BowAccuracySnapshot snapshot() { return service.snapshot(); }
    public String getAccuracyText() {
        return BowAccuracyFormatter.accuracy(service.currentSummary().getAccuracyPercent());
    }
    public String getRecordText() {
        BowAccuracySummary s = service.currentSummary();
        return "Hits: " + s.getHits() + "  Misses: " + s.getMisses() + "  Shots: " + s.getShots();
    }
    public String getStreakText() {
        return "Best hit streak: " + service.currentSummary().getBestHitStreak();
    }
}