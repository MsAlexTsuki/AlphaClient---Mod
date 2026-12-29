package com.alpharip.staffmod.autotext;

import java.util.*;
public final class AutoTextFilter {
 public List<AutoTextEntry> filter(AutoTextSnapshot snapshot,AutoTextQuery query){if(snapshot==null||query==null)throw new IllegalArgumentException("snapshot and query");List<AutoTextEntry> out=new ArrayList<AutoTextEntry>();for(AutoTextEntry e:snapshot.getEntries()){if(!matches(e.getCategory(),query.getCategory())||!matches(e.getStyle(),query.getStyle()))continue;String q=query.getContains();if(q!=null&&!q.trim().isEmpty()&&!e.getText().toLowerCase(Locale.ROOT).contains(q.trim().toLowerCase(Locale.ROOT)))continue;out.add(e);}return Collections.unmodifiableList(out);}
 private boolean matches(String actual,String expected){return expected==null||expected.trim().isEmpty()||actual.equalsIgnoreCase(expected.trim());}
}