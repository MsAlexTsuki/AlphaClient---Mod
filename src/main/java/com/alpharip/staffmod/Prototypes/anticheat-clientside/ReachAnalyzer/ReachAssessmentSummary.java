package com.alpharip.staffmod.Prototypes.anticheat_clientside.ReachAnalyzer;
public final class ReachAssessmentSummary {private final int within,above;public ReachAssessmentSummary(int w,int a){within=w;above=a;}public int getWithinLimitCount(){return within;}public int getAboveLimitCount(){return above;}public int getTotalCount(){return within+above;}}
