package com.alpharip.staffmod.autoclickpatterndetector;
import java.util.List;
/** Coordinates validation, analysis, evidence, sufficiency and bounded history. */
public final class ClickPatternService{
 private final ClickPatternValidator validator;private final ClickPatternAnalyzer analyzer;private final ClickPatternHistory history;
 public ClickPatternService(){this(new ClickPatternValidator(),new ClickPatternAnalyzer(),new InMemoryClickPatternHistory());}
 public ClickPatternService(ClickPatternValidator v,ClickPatternAnalyzer a,ClickPatternHistory h){if(v==null||a==null||h==null)throw new IllegalArgumentException("Dependencies must not be null.");validator=v;analyzer=a;history=h;}
 public ClickPatternResult analyze(List<Long> times,ClickPatternSettings s){String error=validator.validate(times,s);if(error!=null)return ClickPatternResult.rejected(error);ClickPatternAnalysis a=analyzer.analyze(times,s);ClickPatternStatistics st=a.getStatistics();ClickPatternEvidence e=new ClickPatternEvidence(times.size(),st.getCount(),a.getBursts().size(),"intervals="+st.getCount()+", meanMs="+st.getMeanMillis()+", medianMs="+st.getMedianMillis()+", bursts="+a.getBursts().size()+", class="+a.getClassification());ClickPatternResult r=ClickPatternResult.accepted(a,e,ClickPatternConfidence.fromSamples(times.size(),s.getMinimumSamples()));if(s.getHistoryLimit()>0)history.add(new ClickPatternHistoryEntry(System.currentTimeMillis(),times.size(),r),s.getHistoryLimit());return r;}
 public List<ClickPatternHistoryEntry> history(){return history.snapshot();}public List<ClickPatternHistoryEntry> search(ClickPatternQuery q){return new ClickPatternFilter().apply(history.snapshot(),q);}public void clearHistory(){history.clear();}
}