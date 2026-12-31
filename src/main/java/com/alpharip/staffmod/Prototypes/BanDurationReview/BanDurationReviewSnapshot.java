package com.alpharip.staffmod.Prototypes.BanDurationReview;
import java.util.ArrayList;import java.util.Collections;import java.util.List;
public final class BanDurationReviewSnapshot {
 private final List<BanDurationReviewRecord> records;
 public BanDurationReviewSnapshot(List<BanDurationReviewRecord> records){this.records=Collections.unmodifiableList(new ArrayList<BanDurationReviewRecord>(records));}
 public List<BanDurationReviewRecord> getRecords(){return records;}public int size(){return records.size();}
}
