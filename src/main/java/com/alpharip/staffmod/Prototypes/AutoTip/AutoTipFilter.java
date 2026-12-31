package com.alpharip.staffmod.autotip;

import java.util.*;
public final class AutoTipFilter {
 public List<AutoTipRule> filter(List<AutoTipRule> rules,AutoTipQuery q){
  List<AutoTipRule> out=new ArrayList<AutoTipRule>();if(rules==null)return Collections.unmodifiableList(out);
  for(AutoTipRule r:rules){if(r==null)continue;
   if(q!=null&&q.getServerId()!=null&&!q.getServerId().trim().isEmpty()&&!q.getServerId().equalsIgnoreCase(r.getServerId()))continue;
   if(q!=null&&q.getText()!=null&&!q.getText().trim().isEmpty()){String n=q.getText().toLowerCase(Locale.ROOT);
    if(!r.getId().toLowerCase(Locale.ROOT).contains(n)&&!r.getCommand().toLowerCase(Locale.ROOT).contains(n))continue;}
   out.add(r);
  }return Collections.unmodifiableList(out);
 }
}
