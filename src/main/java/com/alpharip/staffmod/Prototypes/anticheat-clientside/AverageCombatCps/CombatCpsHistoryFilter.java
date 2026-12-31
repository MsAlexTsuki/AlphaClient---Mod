package com.alpharip.staffmod.averagecombatcps;
import java.util.ArrayList;import java.util.Collections;import java.util.List;
/** Filters history snapshots without mutating retained entries. */
public final class CombatCpsHistoryFilter{
 public List<CombatCpsHistoryEntry> apply(List<CombatCpsHistoryEntry> entries,CombatCpsQuery q){List<CombatCpsHistoryEntry> out=new ArrayList<CombatCpsHistoryEntry>();if(entries==null)return Collections.unmodifiableList(out);for(CombatCpsHistoryEntry e:entries){if(e==null||e.getResult()==null)continue;CombatCpsResult r=e.getResult();if(q!=null&&q.getClassification()!=null&&r.getClassification()!=q.getClassification())continue;if(q!=null&&q.getMinimumSessions()!=null&&(r.getStatistics()==null||r.getStatistics().getSessionCount()<q.getMinimumSessions()))continue;out.add(e);}return Collections.unmodifiableList(out);}
}