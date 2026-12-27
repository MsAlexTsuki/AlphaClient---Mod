package com.alpharip.staffmod.Prototypes.AppealHeadsUpAlert;
import java.util.*;
public final class AppealAlertFilter {
 public List<AppealAlert> apply(List<AppealAlert> input,AppealAlertRepository repo,AppealAlertQuery q){if(input==null||repo==null)throw new IllegalArgumentException("input and repository required");AppealAlertQuery query=q==null?AppealAlertQuery.all():q;List<AppealAlert> out=new ArrayList<AppealAlert>();
  for(AppealAlert a:input){if(!query.getCaseId().isEmpty()&&!query.getCaseId().equals(a.getCaseId()))continue;if(query.getStatus()!=null&&query.getStatus()!=repo.getStatus(a.getId()))continue;if(query.getPriority()!=null&&query.getPriority()!=a.getPriority())continue;String text=(a.getSummary()+" "+a.getCaseId()+" "+a.getSourceId()).toLowerCase(Locale.ROOT);if(!query.getText().isEmpty()&&!text.contains(query.getText()))continue;out.add(a);}return Collections.unmodifiableList(out);}
}
