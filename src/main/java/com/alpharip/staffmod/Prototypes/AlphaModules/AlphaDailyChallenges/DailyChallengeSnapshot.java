package com.alpharip.staffmod.prototypes.alphadailychallenges;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Immutable display snapshot; prevents GUI code from mutating service state. */
public final class DailyChallengeSnapshot {
    public static final class Item {
        public final String id, title, description, category, difficulty, status;
        public final int progress, target;
        public final double fraction;
        Item(DailyChallengeProgress source) {
            DailyChallenge challenge = source.getChallenge();
            id = challenge.getId(); title = challenge.getTitle(); description = challenge.getDescription();
            category = challenge.getCategory().getLabel(); difficulty = challenge.getDifficulty().getLabel();
            status = source.getStatus().name(); progress = source.getProgress(); target = challenge.getTarget();
            fraction = source.getFraction();
        }
    }
    private final LocalDate date;
    private final List<Item> items;
    private final int completed;
    DailyChallengeSnapshot(DailyChallengeDay day) {
        date = day.getDate(); completed = day.getCompletedCount();
        List<Item> copy = new ArrayList<Item>();
        for (DailyChallengeProgress progress : day.getChallenges()) copy.add(new Item(progress));
        items = Collections.unmodifiableList(copy);
    }
    public LocalDate getDate() { return date; }
    public List<Item> getItems() { return items; }
    public int getCompleted() { return completed; }
    public int getTotal() { return items.size(); }
}
