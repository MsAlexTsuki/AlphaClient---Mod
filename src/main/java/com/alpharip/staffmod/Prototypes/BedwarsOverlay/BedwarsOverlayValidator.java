package com.alpharip.staffmod.Prototypes.BedwarsOverlay;
import java.util.*;
public final class BedwarsOverlayValidator {
 public BedwarsOverlayValidation validate(BedwarsOverlaySnapshot s){List<BedwarsOverlayIssue> i=new ArrayList<BedwarsOverlayIssue>();if(s==null){i.add(new BedwarsOverlayIssue("SNAPSHOT_REQUIRED","Snapshot is required."));return new BedwarsOverlayValidation(i);}
 check("OWN_BEDS",s.getOwnBeds(),i);check("ENEMY_BEDS",s.getEnemyBeds(),i);check("KILLS",s.getKills(),i);check("FINAL_KILLS",s.getFinalKills(),i);
 if(s.getFinalKills()>s.getKills())i.add(new BedwarsOverlayIssue("FINAL_KILLS_EXCEED_KILLS","Final kills cannot exceed total kills."));
 if(s.getStartedAt()<0||s.getCapturedAt()<0)i.add(new BedwarsOverlayIssue("NEGATIVE_TIMESTAMP","Timestamps cannot be negative."));
 return new BedwarsOverlayValidation(i);}
 private void check(String n,int v,List<BedwarsOverlayIssue> i){if(v< -1||v>1000)i.add(new BedwarsOverlayIssue(n+"_OUT_OF_RANGE",n+" must be -1 or between 0 and 1000."));}
}