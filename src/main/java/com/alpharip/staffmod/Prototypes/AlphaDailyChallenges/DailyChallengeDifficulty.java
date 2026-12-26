package com.alpharip.staffmod.prototypes.alphadailychallenges;

public enum DailyChallengeDifficulty {
    EASY("Easy"), NORMAL("Normal"), HARD("Hard");
    private final String label;
    DailyChallengeDifficulty(String label) { this.label = label; }
    public String getLabel() { return label; }
}
