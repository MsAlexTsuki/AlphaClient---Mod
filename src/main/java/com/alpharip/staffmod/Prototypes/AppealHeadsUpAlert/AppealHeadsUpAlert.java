package com.alpharip.staffmod.Prototypes.AppealHeadsUpAlert;
import java.util.*;
/** Compatibility facade preserving the original simple alert API. */
public final class AppealHeadsUpAlert {
 public static final String NAME="Appeal Heads-Up Alert",CATEGORY="StaffMods",STATUS="NEW",REQUIRED_ACCESS="Unconfirmed";
 public static final class Appeal {public final String id,caseId,summary;public final long createdAt;private boolean seen;private Appeal(String i,String c,String s,long t){id=i;caseId=c;summary=s;createdAt=t;}}
 private final Map<String,Appeal> appeals=new LinkedHashMap<String,Appeal>();
 public synchronized void add(String id,String caseId,String summary){String i=req(id);appeals.put(i,new Appeal(i,req(caseId),req(summary),System.currentTimeMillis()));}
 public synchronized List<Appeal> unseen(){List<Appeal> out=new ArrayList<Appeal>();for(Appeal a:appeals.values())if(!a.seen)out.add(a);return Collections.unmodifiableList(out);}
 public synchronized void markSeen(String id){Appeal a=appeals.get(req(id));if(a!=null)a.seen=true;}
 public synchronized List<Appeal> snapshot(){return Collections.unmodifiableList(new ArrayList<Appeal>(appeals.values()));}
 public synchronized int size(){return appeals.size();}public synchronized void clear(){appeals.clear();}
 private static String req(String s){if(s==null||s.trim().isEmpty())throw new IllegalArgumentException("value required");return s.trim();}
}
