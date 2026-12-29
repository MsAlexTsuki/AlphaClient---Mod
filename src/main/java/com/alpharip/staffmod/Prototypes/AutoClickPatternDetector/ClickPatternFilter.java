package com.alpharip.staffmod.autoclickpatterndetector;
import java.util.ArrayList;import java.util.Collections;import java.util.List;
/** Filters retained records by classification and minimum sample count. */
public final class ClickPatternFilter{
 public List<ClickPatternHistoryEntry> apply(List<ClickPatternHistoryEntry> entries,ClickPatternQuery q){List<ClickPatternHistoryEntry> out=new ArrayList<ClickPatternHistoryEntry>();if(entries==null)return Collections.unmodifiableList(out);for(ClickPatternHistoryEntry e:entries){if(e==null||e.getResult()==null||e.getResult().getAnalysis()==null)continue;if(q!=null&&q.getClassification()!=null&&e.getResult().getAnalysis().getClassification()!=q.getClassification())continue;if(q!=null&&q.getMinimumSamples()!=null&&e.getSampleCount()<q.getMinimumSamples())continue;out.add(e);}return Collections.unmodifiableList(out);}
}