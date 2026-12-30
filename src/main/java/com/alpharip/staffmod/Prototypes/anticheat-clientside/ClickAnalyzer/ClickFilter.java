package com.alpharip.staffmod.clickanalyzer;
import java.util.*;public final class ClickFilter {public List<ClickSession> apply(List<ClickSession> in,ClickQuery q){List<ClickSession> out=new ArrayList<ClickSession>();if(in!=null)for(ClickSession s:in)if(s!=null&&(q==null||q.getText().isEmpty()||s.getId().toLowerCase(java.util.Locale.ROOT).contains(q.getText())))out.add(s);return out;}}
