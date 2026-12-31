package com.alpharip.staffmod.armorupgradecomparison;
public final class ArmorComparisonSettingsFactory {
    public ArmorComparisonSettings create(ArmorComparisonPreset preset){return (preset==null?ArmorComparisonPreset.BALANCED:preset).settings();}
}