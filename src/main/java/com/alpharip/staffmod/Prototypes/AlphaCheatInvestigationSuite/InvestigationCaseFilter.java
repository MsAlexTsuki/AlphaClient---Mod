package com.alpharip.staffmod.alphacheatinvestigationsuite;

import java.util.ArrayList; import java.util.Collections; import java.util.List;

public final class InvestigationCaseFilter {
 public List<InvestigationCase> apply(List<InvestigationCase> input,InvestigationCaseQuery q){List<InvestigationCase> out=new ArrayList<InvestigationCase>();if(input==null)return out;for(InvestigationCase c:input){if(c==null)continue;if(q!=null&&q.getStatus()!=null&&c.getStatus()!=q.getStatus())continue;if(q!=null&&q.getAssignee()!=null&&!q.getAssignee().equalsIgnoreCase(c.getAssignee()==null?"":c.getAssignee()))continue;String text=q==null||q.getText()==null?"":q.getText().toLowerCase();if(!text.isEmpty()&&!((c.getReference()!=null&&c.getReference().toLowerCase().contains(text))||(c.getTitle()!=null&&c.getTitle().toLowerCase().contains(text))||(c.getDescription()!=null&&c.getDescription().toLowerCase().contains(text))))continue;out.add(c);}return Collections.unmodifiableList(out);}
}
