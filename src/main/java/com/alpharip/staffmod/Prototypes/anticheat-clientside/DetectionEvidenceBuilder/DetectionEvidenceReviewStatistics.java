package com.alpharip.staffmod.prototypes.anticheatclientside.detectionevidencebuilder;
/** Descriptive counts, not a detection confidence score. */
public final class DetectionEvidenceReviewStatistics {
 private final int itemCount,distinctCategoryCount,emptyCategoryCount,emptyDescriptionCount,timestampDecreaseCount;
 private final long earliestTimestampMillis,latestTimestampMillis;
 public DetectionEvidenceReviewStatistics(int n,int categories,int emptyCategories,int emptyDescriptions,int decreases,long earliest,long latest){
  itemCount=n;distinctCategoryCount=categories;emptyCategoryCount=emptyCategories;emptyDescriptionCount=emptyDescriptions;timestampDecreaseCount=decreases;earliestTimestampMillis=earliest;latestTimestampMillis=latest;
 }
 public int getItemCount(){return itemCount;} public int getDistinctCategoryCount(){return distinctCategoryCount;}
 public int getEmptyCategoryCount(){return emptyCategoryCount;} public int getEmptyDescriptionCount(){return emptyDescriptionCount;}
 public int getTimestampDecreaseCount(){return timestampDecreaseCount;} public long getEarliestTimestampMillis(){return earliestTimestampMillis;}
 public long getLatestTimestampMillis(){return latestTimestampMillis;} public boolean hasTimestampRange(){return itemCount>0;}
}
