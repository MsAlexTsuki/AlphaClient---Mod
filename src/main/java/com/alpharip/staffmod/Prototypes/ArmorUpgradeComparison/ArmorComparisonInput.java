package com.alpharip.staffmod.Prototypes.ArmorUpgradeComparison;
/** Named pair of caller-provided loadouts and settings for a comparison request. */
public final class ArmorComparisonInput {
    private final ArmorLoadout current,candidate;private final ArmorComparisonSettings settings;
    public ArmorComparisonInput(ArmorLoadout current,ArmorLoadout candidate,ArmorComparisonSettings settings){this.current=current;this.candidate=candidate;this.settings=settings;}
    public ArmorLoadout getCurrent(){return current;} public ArmorLoadout getCandidate(){return candidate;} public ArmorComparisonSettings getSettings(){return settings;}
}