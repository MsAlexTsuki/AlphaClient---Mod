package com.alpharip.staffmod.prototypes.anticheatclientside.detectionevidencebuilder;
import java.util.ArrayList; import java.util.Collections; import java.util.Comparator; import java.util.HashSet; import java.util.List; import java.util.Set;
/** Validates notes and creates descriptive statistics plus a stable sorted view. */
public final class DetectionEvidenceReviewAnalyzer {
 private final DetectionEvidenceReviewValidator validator=new DetectionEvidenceReviewValidator();
 public DetectionEvidenceReviewResult analyze(List<DetectionEvidenceBuilder.EvidenceItem> items,DetectionEvidenceReviewSettings settings){
  DetectionEvidenceReviewValidation v=validator.validate(items,settings);
  if(!v.isValid())return new DetectionEvidenceReviewResult(v,new DetectionEvidenceReviewStatistics(0,0,0,0,0,0L,0L),new DetectionEvidenceTimeline(Collections.<DetectionEvidenceTimeline.Entry>emptyList()));
  Set<String> categories=new HashSet<String>(); int ec=0,ed=0,decreases=0; long earliest=0L,latest=0L;
  List<DetectionEvidenceTimeline.Entry> timeline=new ArrayList<DetectionEvidenceTimeline.Entry>();
  for(int i=0;i<items.size();i++){DetectionEvidenceBuilder.EvidenceItem e=items.get(i);categories.add(e.category);
   if(e.category.trim().isEmpty())ec++;if(e.description.trim().isEmpty())ed++;
   if(i==0){earliest=e.timestampMillis;latest=e.timestampMillis;}else{if(e.timestampMillis<items.get(i-1).timestampMillis)decreases++;earliest=Math.min(earliest,e.timestampMillis);latest=Math.max(latest,e.timestampMillis);}
   timeline.add(new DetectionEvidenceTimeline.Entry(i,e));
  }
  Collections.sort(timeline,new Comparator<DetectionEvidenceTimeline.Entry>(){public int compare(DetectionEvidenceTimeline.Entry a,DetectionEvidenceTimeline.Entry b){
   int c=Long.compare(a.getItem().timestampMillis,b.getItem().timestampMillis);return c!=0?c:Integer.compare(a.getOriginalIndex(),b.getOriginalIndex());}});
  return new DetectionEvidenceReviewResult(v,new DetectionEvidenceReviewStatistics(items.size(),categories.size(),ec,ed,decreases,earliest,latest),new DetectionEvidenceTimeline(timeline));
 }
}
