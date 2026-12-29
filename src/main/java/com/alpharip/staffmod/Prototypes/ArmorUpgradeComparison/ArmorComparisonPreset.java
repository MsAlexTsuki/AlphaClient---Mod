package com.alpharip.staffmod.Prototypes.ArmorUpgradeComparison;
public enum ArmorComparisonPreset {
    BALANCED(0.5,0.5), PROTECTION_FOCUSED(0.8,0.2), DURABILITY_FOCUSED(0.2,0.8);
    private final double protection,durability;
    ArmorComparisonPreset(double p,double d){protection=p;durability=d;}
    public ArmorComparisonSettings settings(){return new ArmorComparisonSettings(protection,durability);}
}