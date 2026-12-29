package com.alpharip.staffmod.Prototypes.ArmorUpgradeComparison;
import java.util.List;
public final class ArmorComparisonStatistics {
    public int countUpgrades(List<ArmorComparisonResult> entries){int n=0;if(entries!=null)for(ArmorComparisonResult r:entries)if(r!=null&&r.isCandidateUpgrade())n++;return n;}
    public int countDowngrades(List<ArmorComparisonResult> entries){int n=0;if(entries!=null)for(ArmorComparisonResult r:entries)if(r!=null&&r.getStatus()==ArmorComparisonStatus.SUCCESS&&r.getScoreDifference()<-0.000001)n++;return n;}
}