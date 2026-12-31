package com.alpharip.staffmod.Prototypes.AlphaInvestigationStudio;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
public final class InvestigationEventSearch {
 public List<InvestigationEvent> search(List<InvestigationEvent> events,String query){List<InvestigationEvent> out=new ArrayList<InvestigationEvent>();if(events==null||query==null||query.trim().isEmpty())return Collections.unmodifiableList(out);String q=query.trim().toLowerCase(Locale.ROOT);for(InvestigationEvent e:events)if(e!=null&&(e.getSummary().toLowerCase(Locale.ROOT).contains(q)||e.getType().toLowerCase(Locale.ROOT).contains(q)||e.getActor().toLowerCase(Locale.ROOT).contains(q)))out.add(e);return Collections.unmodifiableList(out);}
}
