package com.alpharip.staffmod.Prototypes.ArmorUpgradeComparison;
public final class ArmorComparisonSettingsFactory {
    public ArmorComparisonSettings create(ArmorComparisonPreset preset){return (preset==null?ArmorComparisonPreset.BALANCED:preset).settings();}
}