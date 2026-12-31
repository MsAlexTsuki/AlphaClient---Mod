package com.alpharip.staffmod.prototypes.alphadailychallenges;

public enum DailyChallengeCategory {
    COMBAT("Combat"), MOVEMENT("Movement"), MINING("Mining"),
    EXPLORATION("Exploration"), COLLECTION("Collection"), GENERAL("General");
    private final String label;
    DailyChallengeCategory(String label) { this.label = label; }
    public String getLabel() { return label; }
}
