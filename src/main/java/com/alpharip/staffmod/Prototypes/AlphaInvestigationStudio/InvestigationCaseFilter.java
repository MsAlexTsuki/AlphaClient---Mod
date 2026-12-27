package com.alpharip.staffmod.Prototypes.AlphaInvestigationStudio;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
public final class InvestigationCaseFilter {
 public List<InvestigationCase> filter(List<InvestigationCase> cases,InvestigationStatus status,InvestigationPriority priority,String assignee){List<InvestigationCase> out=new ArrayList<InvestigationCase>();if(cases==null)return Collections.unmodifiableList(out);for(InvestigationCase c:cases){if(c==null)continue;if(status!=null&&c.getStatus()!=status)continue;if(priority!=null&&c.getPriority()!=priority)continue;if(assignee!=null&&!assignee.trim().isEmpty()&&!assignee.equalsIgnoreCase(c.getAssignee()))continue;out.add(c);}return Collections.unmodifiableList(out);}
}
