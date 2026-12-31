package com.alpharip.staffmod.Prototypes.BanDurationReview;
public final class BanDurationReviewEntry {
 private final BanDurationReviewRecord record;private final long capturedAtMillis;
 public BanDurationReviewEntry(BanDurationReviewRecord record,long capturedAtMillis){this.record=record;this.capturedAtMillis=capturedAtMillis;}
 public BanDurationReviewRecord getRecord(){return record;}public long getCapturedAtMillis(){return capturedAtMillis;}
}
