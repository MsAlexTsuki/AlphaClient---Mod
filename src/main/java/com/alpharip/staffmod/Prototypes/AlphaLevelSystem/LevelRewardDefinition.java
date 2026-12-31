package com.alpharip.staffmod.alphalevelsystem;

/** One reward ID assigned to a level. The ID is opaque and may represent any reward type. */
public final class LevelRewardDefinition {
    private final int level;
    private final String id;

    public LevelRewardDefinition(int level, String id) {
        if (level < 1) throw new IllegalArgumentException("level must be positive");
        if (id == null || id.trim().isEmpty()) throw new IllegalArgumentException("reward id is required");
        this.level = level;
        this.id = id.trim();
    }

    public int getLevel() { return level; }
    public String getId() { return id; }
}
