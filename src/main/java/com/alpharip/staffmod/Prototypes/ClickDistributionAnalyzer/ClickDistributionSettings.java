package com.alpharip.staffmod.clickdistributionanalyzer;

/** Immutable analysis and retention limits. */
public final class ClickDistributionSettings {private final int maximumValues,historyLimit,bucketCount,topFrequencyLimit;public ClickDistributionSettings(int m,int h,int b,int f){maximumValues=Math.max(1,m);historyLimit=Math.max(1,h);bucketCount=Math.max(1,Math.min(100,b));topFrequencyLimit=Math.max(1,f);}public static ClickDistributionSettings defaults(){return new ClickDistributionSettings(50000,100,10,10);}public int getMaximumValues(){return maximumValues;}public int getHistoryLimit(){return historyLimit;}public int getBucketCount(){return bucketCount;}public int getTopFrequencyLimit(){return topFrequencyLimit;}}
