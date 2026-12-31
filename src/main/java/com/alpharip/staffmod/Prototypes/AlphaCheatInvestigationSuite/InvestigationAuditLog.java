package com.alpharip.staffmod.alphacheatinvestigationsuite;

import java.util.ArrayList; import java.util.Collections; import java.util.List;

/** Bounded in-memory activity log; not a security-grade immutable audit trail. */
public final class InvestigationAuditLog {
 private final int limit; private final List<InvestigationActivity> entries=new ArrayList<InvestigationActivity>();
 public InvestigationAuditLog(){this(500);} public InvestigationAuditLog(int limit){if(limit<1)throw new IllegalArgumentException("Limit must be positive.");this.limit=limit;} public synchronized void add(InvestigationActivity a){if(a==null)return;entries.add(a);while(entries.size()>limit)entries.remove(0);} public synchronized List<InvestigationActivity> list(String caseId){List<InvestigationActivity> out=new ArrayList<InvestigationActivity>();for(InvestigationActivity a:entries)if(caseId==null||caseId.equals(a.getCaseId()))out.add(a);return Collections.unmodifiableList(out);} public synchronized void clear(){entries.clear();}
}
