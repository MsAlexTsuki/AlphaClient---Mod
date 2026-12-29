package com.alpharip.staffmod.Prototypes.ArmorUpgradeComparison;
import java.util.EnumMap;
import java.util.Map;
public final class ArmorComparisonService {
    private final ArmorComparisonValidator validator=new ArmorComparisonValidator();
    private final ArmorComparisonScorer scorer=new ArmorComparisonScorer();
    private final ArmorComparisonHistory history=new ArmorComparisonHistory(50);
    public synchronized ArmorComparisonResult compare(ArmorLoadout current,ArmorLoadout candidate,ArmorComparisonSettings settings,boolean protection,boolean durability){
        String error=validator.validate(current);if(error==null)error=validator.validate(candidate);if(error==null)error=validator.validate(settings);
        if(error!=null)return ArmorComparisonResult.failure(ArmorComparisonStatus.INVALID_INPUT,error);
        if(!protection&&!durability)return ArmorComparisonResult.failure(ArmorComparisonStatus.INVALID_INPUT,"At least one comparison metric must be enabled.");
        EnumMap<ArmorSlot,ArmorSlotComparison> results=new EnumMap<ArmorSlot,ArmorSlotComparison>(ArmorSlot.class);
        double currentTotal=0,candidateTotal=0;int count=0;
        for(ArmorSlot slot:ArmorSlot.values()){
            ArmorPiece a=current.get(slot),b=candidate.get(slot);
            if(a==null&&b==null)continue;
            double ap=a==null?0:a.getProtection(),bp=b==null?0:b.getProtection();
            double ad=a==null?0:a.getDurabilityRatio(),bd=b==null?0:b.getDurabilityRatio();
            double as=scorer.score(ap,ad,settings,protection,durability),bs=scorer.score(bp,bd,settings,protection,durability);
            results.put(slot,new ArmorSlotComparison(slot,ap,bp,ad,bd,as,bs));currentTotal+=as;candidateTotal+=bs;count++;
        }
        if(count==0)return ArmorComparisonResult.failure(ArmorComparisonStatus.INVALID_INPUT,"At least one armor piece is required.");
        ArmorComparisonResult result=ArmorComparisonResult.success(currentTotal/count,candidateTotal/count,results);
        history.add(result);return result;
    }
    public synchronized java.util.List<ArmorComparisonResult> getHistory(){return history.snapshot();}
    public synchronized void clearHistory(){history.clear();}
}