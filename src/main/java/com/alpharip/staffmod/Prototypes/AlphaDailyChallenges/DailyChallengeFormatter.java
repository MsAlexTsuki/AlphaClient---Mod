package com.alpharip.staffmod.prototypes.alphadailychallenges;

public final class DailyChallengeFormatter {
    private DailyChallengeFormatter() { }
    public static String progress(DailyChallengeSnapshot.Item item) {
        return item.progress + " / " + item.target;
    }
    public static String status(DailyChallengeSnapshot.Item item) {
        if ("COMPLETED".equals(item.status)) return "Completed";
        if ("IN_PROGRESS".equals(item.status)) return "In progress";
        return "Not started";
    }
    public static String details(DailyChallengeSnapshot.Item item) {
        return item.category + " | " + item.difficulty + " | " + progress(item);
    }
}
