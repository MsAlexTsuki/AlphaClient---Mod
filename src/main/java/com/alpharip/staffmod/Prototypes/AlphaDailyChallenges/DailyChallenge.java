package com.alpharip.staffmod.prototypes.alphadailychallenges;

/** Immutable definition of one challenge. */
public final class DailyChallenge {
    private final String id, title, description;
    private final DailyChallengeCategory category;
    private final DailyChallengeDifficulty difficulty;
    private final int target;

    public DailyChallenge(String id, String title, String description,
                          DailyChallengeCategory category, DailyChallengeDifficulty difficulty, int target) {
        this.id = DailyChallengeValidator.requireText(id, "id");
        this.title = DailyChallengeValidator.requireText(title, "title");
        this.description = DailyChallengeValidator.requireText(description, "description");
        this.category = DailyChallengeValidator.require(category, "category");
        this.difficulty = DailyChallengeValidator.require(difficulty, "difficulty");
        this.target = DailyChallengeValidator.requirePositive(target, "target");
    }
    public String getId() { return id; }
    public String getTitle() { return title; }
    public String getDescription() { return description; }
    public DailyChallengeCategory getCategory() { return category; }
    public DailyChallengeDifficulty getDifficulty() { return difficulty; }
    public int getTarget() { return target; }
}
