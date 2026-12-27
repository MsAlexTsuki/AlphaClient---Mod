package com.alpharip.staffmod.Prototypes.AlphaInvestigationStudio;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
public final class InvestigationCaseSearch {
 public List<InvestigationCase> search(List<InvestigationCase> cases,String query){List<InvestigationCase> out=new ArrayList<InvestigationCase>();if(cases==null)return Collections.unmodifiableList(out);String q=query==null?"":query.trim().toLowerCase(Locale.ROOT);for(InvestigationCase c:cases)if(c!=null&&(q.isEmpty()||c.getId().toLowerCase(Locale.ROOT).contains(q)||c.getTitle().toLowerCase(Locale.ROOT).contains(q)||c.getDescription().toLowerCase(Locale.ROOT).contains(q)||c.getAssignee().toLowerCase(Locale.ROOT).contains(q)))out.add(c);return Collections.unmodifiableList(out);}
}
