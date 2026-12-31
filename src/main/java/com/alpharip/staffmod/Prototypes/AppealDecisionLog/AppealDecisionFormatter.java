package com.alpharip.staffmod.Prototypes.AppealDecisionLog;
import java.time.format.DateTimeFormatter;
public final class AppealDecisionFormatter {
    private AppealDecisionFormatter(){}
    public static String format(AppealDecisionEntry entry){
        if(entry==null)return "";
        return entry.getDecision().name()+" | appeal="+entry.getAppealId()+" | by="+entry.getActorId()
                +" | at="+DateTimeFormatter.ISO_INSTANT.format(entry.getDecidedAt())
                +(entry.getRationale().isEmpty()?"":" | reason="+entry.getRationale())
                +(entry.getSupersedesDecisionId().isEmpty()?"":" | supersedes="+entry.getSupersedesDecisionId());
    }
}
