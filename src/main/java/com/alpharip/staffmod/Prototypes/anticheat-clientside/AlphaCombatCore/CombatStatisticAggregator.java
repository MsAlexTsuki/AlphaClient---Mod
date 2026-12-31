package com.alpharip.staffmod.alphacombatcore;

import java.util.ArrayList; import java.util.LinkedHashMap; import java.util.List; import java.util.Map;

public final class CombatStatisticAggregator { public List<CombatStatisticSummary> summarize(List<CombatStatistic> values){Map<String,List<CombatStatistic>> groups=new LinkedHashMap<String,List<CombatStatistic>>();if(values!=null)for(CombatStatistic s:values){String k=s.getName()+"|"+s.getUnit();if(!groups.containsKey(k))groups.put(k,new ArrayList<CombatStatistic>());groups.get(k).add(s);}List<CombatStatisticSummary> out=new ArrayList<CombatStatisticSummary>();for(List<CombatStatistic> g:groups.values()){double sum=0,min=Double.POSITIVE_INFINITY,max=Double.NEGATIVE_INFINITY;for(CombatStatistic s:g){sum+=s.getValue();min=Math.min(min,s.getValue());max=Math.max(max,s.getValue());}CombatStatistic f=g.get(0);out.add(new CombatStatisticSummary(f.getName(),f.getUnit(),g.size(),sum/g.size(),min,max));}return out;} }
