package com.alpharip.staffmod.Prototypes.ArmorUpgradeComparison;
public final class ArmorComparisonSettings {
    private final double protectionWeight, durabilityWeight;
    public ArmorComparisonSettings(double protectionWeight,double durabilityWeight){
        this.protectionWeight=protectionWeight; this.durabilityWeight=durabilityWeight;
    }
    public static ArmorComparisonSettings balanced(){return new ArmorComparisonSettings(0.5,0.5);}
    public double getProtectionWeight(){return protectionWeight;}
    public double getDurabilityWeight(){return durabilityWeight;}
}