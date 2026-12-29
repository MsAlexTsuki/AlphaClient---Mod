package com.alpharip.staffmod.Prototypes.ArmorUpgradeComparison;
public final class ArmorSlotComparison {
    private final ArmorSlot slot; private final double currentProtection,candidateProtection;
    private final double currentDurability,candidateDurability,currentScore,candidateScore;
    public ArmorSlotComparison(ArmorSlot slot,double cp,double np,double cd,double nd,double cs,double ns){
        this.slot=slot;currentProtection=cp;candidateProtection=np;currentDurability=cd;candidateDurability=nd;currentScore=cs;candidateScore=ns;
    }
    public ArmorSlot getSlot(){return slot;} public double getCurrentProtection(){return currentProtection;}
    public double getCandidateProtection(){return candidateProtection;} public double getCurrentDurability(){return currentDurability;}
    public double getCandidateDurability(){return candidateDurability;} public double getCurrentScore(){return currentScore;}
    public double getCandidateScore(){return candidateScore;} public double getScoreDifference(){return candidateScore-currentScore;}
}