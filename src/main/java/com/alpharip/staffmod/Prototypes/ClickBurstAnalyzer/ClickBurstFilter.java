package com.alpharip.staffmod.clickburstanalyzer;

import java.util.ArrayList; import java.util.Collections; import java.util.List;
/** Filters session snapshots without mutating repository contents. */
public final class ClickBurstFilter {
 public List<ClickBurstSession> apply(List<ClickBurstSession> sessions,ClickBurstQuery query){List<ClickBurstSession> out=new ArrayList<ClickBurstSession>();if(sessions!=null)for(ClickBurstSession s:sessions)if(s!=null&&(query==null||query.getText().length()==0||s.getId().toLowerCase(java.util.Locale.ROOT).contains(query.getText())))out.add(s);return Collections.unmodifiableList(out);}
}
