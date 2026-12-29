package com.alpharip.staffmod.Prototypes.ArmorUpgradeComparison;
public final class ArmorComparisonScorer {
    public double score(double protection,double durability,ArmorComparisonSettings settings,boolean useProtection,boolean useDurability){
        double pw=useProtection?settings.getProtectionWeight():0, dw=useDurability?settings.getDurabilityWeight():0;
        double total=pw+dw;if(total<=0)return 0;
        return ((protection*pw)+(durability*100.0*dw))/total;
    }
}