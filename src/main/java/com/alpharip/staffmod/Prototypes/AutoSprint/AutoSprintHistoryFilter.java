package com.alpharip.staffmod.autosprint;
import java.util.*; public final class AutoSprintHistoryFilter {public List<AutoSprintDecision> filter(List<AutoSprintDecision> in,AutoSprintQuery q){List<AutoSprintDecision> out=new ArrayList<AutoSprintDecision>();if(in!=null)for(AutoSprintDecision d:in)if(q==null||q.matches(d))out.add(d);return Collections.unmodifiableList(out);}}
