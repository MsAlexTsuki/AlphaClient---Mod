package com.alpharip.staffmod.Prototypes.ArmorUpgradeComparison;
import java.util.Collections;
import java.util.EnumMap;
import java.util.Map;
public final class ArmorComparisonResult {
    private final ArmorComparisonStatus status;
    private final String message;
    private final double currentScore,candidateScore,scoreDifference;
    private final Map<ArmorSlot,ArmorSlotComparison> slots;
    private ArmorComparisonResult(ArmorComparisonStatus status,String message,double current,double candidate,Map<ArmorSlot,ArmorSlotComparison> slots){
        this.status=status;this.message=message;this.currentScore=current;this.candidateScore=candidate;this.scoreDifference=candidate-current;
        EnumMap<ArmorSlot,ArmorSlotComparison> copy=new EnumMap<ArmorSlot,ArmorSlotComparison>(ArmorSlot.class);
        if(slots!=null)copy.putAll(slots);this.slots=Collections.unmodifiableMap(copy);
    }
    public static ArmorComparisonResult success(double current,double candidate,Map<ArmorSlot,ArmorSlotComparison> slots){return new ArmorComparisonResult(ArmorComparisonStatus.SUCCESS,"Comparison completed.",current,candidate,slots);}
    public static ArmorComparisonResult failure(ArmorComparisonStatus status,String message){return new ArmorComparisonResult(status,message,0,0,null);}
    public ArmorComparisonStatus getStatus(){return status;} public String getMessage(){return message;}
    public double getCurrentScore(){return currentScore;} public double getCandidateScore(){return candidateScore;}
    public double getScoreDifference(){return scoreDifference;} public Map<ArmorSlot,ArmorSlotComparison> getSlots(){return slots;}
    public boolean isCandidateUpgrade(){return status==ArmorComparisonStatus.SUCCESS&&scoreDifference>0.000001;}
}