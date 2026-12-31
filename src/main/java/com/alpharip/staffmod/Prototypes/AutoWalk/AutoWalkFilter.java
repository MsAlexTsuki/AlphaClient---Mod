package com.alpharip.staffmod.autowalk;

import java.util.*; public final class AutoWalkFilter {
 public List<AutoWalkStopRule> filter(List<AutoWalkStopRule> rules,AutoWalkQuery q){List<AutoWalkStopRule> out=new ArrayList<AutoWalkStopRule>();if(rules==null)return Collections.unmodifiableList(out);
  for(AutoWalkStopRule r:rules){if(r==null)continue;if(q!=null&&q.getConditionKey()!=null&&!q.getConditionKey().trim().isEmpty()&&!q.getConditionKey().equals(r.getConditionKey()))continue;
   if(q!=null&&q.getText()!=null&&!q.getText().trim().isEmpty()){String n=q.getText().toLowerCase(Locale.ROOT);if(!r.getId().toLowerCase(Locale.ROOT).contains(n)&&!r.getDescription().toLowerCase(Locale.ROOT).contains(n))continue;}out.add(r);}
  return Collections.unmodifiableList(out);
 }
}
