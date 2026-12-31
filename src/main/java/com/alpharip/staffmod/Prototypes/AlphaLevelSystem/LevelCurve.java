package com.alpharip.staffmod.alphalevelsystem;

/** Supplies the XP cost to advance from a given level. Values are intentionally configuration-driven. */
public interface LevelCurve {
    long getXpRequiredForNextLevel(int currentLevel);
}
