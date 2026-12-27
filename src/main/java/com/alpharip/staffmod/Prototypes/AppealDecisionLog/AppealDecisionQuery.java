package com.alpharip.staffmod.Prototypes.AppealDecisionLog;
import java.time.Instant;
public final class AppealDecisionQuery {
    private final String appealId, actorId, text;
    private final AppealDecisionType type;
    private final Instant from, until;
    public AppealDecisionQuery(String appealId,String actorId,AppealDecisionType type,String text,Instant from,Instant until) {
        this.appealId=clean(appealId);this.actorId=clean(actorId);this.type=type;this.text=clean(text);this.from=from;this.until=until;
        if(from!=null&&until!=null&&from.isAfter(until))throw new IllegalArgumentException("Start time must not be after end time");
    }
    private static String clean(String s){return s==null?"":s.trim().toLowerCase(java.util.Locale.ROOT);}
    public String getAppealId(){return appealId;}
    public String getActorId(){return actorId;}
    public AppealDecisionType getType(){return type;}
    public String getText(){return text;}
    public Instant getFrom(){return from;}
    public Instant getUntil(){return until;}
}
