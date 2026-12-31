package com.alpharip.staffmod.prototypes.anticheatclientside.detectionevidencebuilder;
/** Formats evidence diagnostics and chronological notes. */
public final class DetectionEvidenceReviewReportFormatter {
 public String format(DetectionEvidenceReviewResult result){
  if(result==null)return "Evidence review: no result supplied.";
  StringBuilder out=new StringBuilder("Detection evidence review\nValid: ").append(result.isValid()).append('\n');
  if(!result.isValid()){for(String m:result.getValidation().getMessages())out.append("- ").append(m).append('\n');return out.toString();}
  DetectionEvidenceReviewStatistics s=result.getStatistics();
  out.append("Evidence items: ").append(s.getItemCount()).append('\n').append("Distinct categories: ").append(s.getDistinctCategoryCount()).append('\n')
   .append("Empty categories: ").append(s.getEmptyCategoryCount()).append('\n').append("Empty descriptions: ").append(s.getEmptyDescriptionCount()).append('\n')
   .append("Timestamp decreases in insertion order: ").append(s.getTimestampDecreaseCount()).append('\n');
  if(s.hasTimestampRange())out.append("Earliest timestamp (ms): ").append(s.getEarliestTimestampMillis()).append('\n').append("Latest timestamp (ms): ").append(s.getLatestTimestampMillis()).append('\n');
  out.append("Chronological entries:\n");
  for(DetectionEvidenceTimeline.Entry e:result.getTimeline().getEntries()){DetectionEvidenceBuilder.EvidenceItem i=e.getItem();out.append("[").append(i.timestampMillis).append("] ").append(i.category).append(": ").append(i.description).append(" (original index ").append(e.getOriginalIndex()).append(")\n");}
  return out.append("Interpretation: caller-supplied notes are organized, not authenticated or evaluated as proof of cheating.").toString();
 }
}
