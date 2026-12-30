package com.alpharip.staffmod.staffops.ideas;

import java.util.LinkedHashMap;
import java.util.Map;
/** Computes descriptive metadata only; does not execute investigation rules. */
public final class InvestigationRuleAnalysisEngine {
 public InvestigationRuleStatistics analyze(InvestigationRuleSnapshot snapshot){
  Map<String,Integer> n=new LinkedHashMap<String,Integer>(),s=new LinkedHashMap<String,Integer>(),r=new LinkedHashMap<String,Integer>(),tuples=new LinkedHashMap<String,Integer>();
  int bn=0,bs=0,br=0,d=0;
  for(InvestigationDetectionRules.Rule rule:snapshot.getRules()){if(rule==null)continue;String name=rule.getName(),signal=rule.getSignal(),response=rule.getResponse();
   if(name.length()==0)bn++;if(signal.length()==0)bs++;if(response.length()==0)br++;inc(n,name);inc(s,signal);inc(r,response);
   String key=enc(name)+enc(signal)+enc(response);int seen=tuples.containsKey(key)?tuples.get(key):0;if(seen>0)d++;tuples.put(key,seen+1);
  }
  return new InvestigationRuleStatistics(snapshot.size(),bn,bs,br,d,n,s,r);
 }
 private static void inc(Map<String,Integer> m,String k){m.put(k,m.containsKey(k)?m.get(k)+1:1);}
 private static String enc(String v){return v.length()+":"+v;}
}
