package com.alpharip.staffmod.clickconsistencianalyzer;

import java.util.ArrayList;import java.util.Collections;import java.util.List;
/** Filters session snapshots without mutating repository contents. */
public final class ClickConsistencyFilter {
 public List<ClickConsistencySession> apply(List<ClickConsistencySession> sessions,ClickConsistencyQuery query){List<ClickConsistencySession>out=new ArrayList<ClickConsistencySession>();if(sessions!=null)for(ClickConsistencySession s:sessions)if(s!=null&&(query==null||query.getText().length()==0||s.getId().toLowerCase(java.util.Locale.ROOT).contains(query.getText())))out.add(s);return Collections.unmodifiableList(out);}
}
