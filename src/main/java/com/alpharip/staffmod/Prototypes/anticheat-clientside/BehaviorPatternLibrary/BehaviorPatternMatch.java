package com.alpharip.staffmod.staffops.ideas;

/** Describes a matched occurrence without producing a cheat verdict. */
public final class BehaviorPatternMatch {
    private final String patternId;
    private final String patternName;
    private final int startIndex;
    private final int length;

    public BehaviorPatternMatch(String patternId, String patternName, int startIndex, int length) {
        this.patternId = patternId;
        this.patternName = patternName;
        this.startIndex = startIndex;
        this.length = length;
    }

    public String getPatternId() { return patternId; }
    public String getPatternName() { return patternName; }
    public int getStartIndex() { return startIndex; }
    public int getLength() { return length; }
}
