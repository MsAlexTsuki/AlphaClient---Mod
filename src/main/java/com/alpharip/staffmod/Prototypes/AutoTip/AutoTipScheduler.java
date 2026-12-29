package com.alpharip.staffmod.autotip;

import java.util.*;
public final class AutoTipScheduler {
 public AutoTipPlan plan(List<AutoTipRule> rules,AutoTipContext c,AutoTipHistory h){
  List<AutoTipRule> due=new ArrayList<AutoTipRule>();
  if(rules==null||c==null||h==null||c.getServerId()==null||c.getNowMillis()<0L)return new AutoTipPlan(due);
  for(AutoTipRule r:rules){if(r==null||!r.isEnabled()||!c.getServerId().equalsIgnoreCase(r.getServerId()))continue;
   long last=h.getLastAttemptMillis(r.getId());
   if(last<0L||(c.getNowMillis()>=last&&c.getNowMillis()-last>=r.getIntervalMillis()))due.add(r);
  } return new AutoTipPlan(due);
 }
}
