package com.alpharip.staffmod.attacktiminganalyzer;
public final class AttackTimingSettings {
    private final int maxSamples,windowSize;
    public AttackTimingSettings(int maxSamples,int windowSize){
        this.maxSamples=Math.max(1,maxSamples);
        this.windowSize=Math.max(1,Math.min(windowSize,this.maxSamples));
    }
    public static AttackTimingSettings defaults(){return new AttackTimingSettings(512,100);}
    public int getMaxSamples(){return maxSamples;}
    public int getWindowSize(){return windowSize;}
}
