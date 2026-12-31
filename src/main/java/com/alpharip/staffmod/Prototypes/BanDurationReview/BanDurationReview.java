package com.alpharip.staffmod.Prototypes.BanDurationReview;
import java.util.ArrayList;import java.util.Collections;import java.util.List;
/** Compatibility facade retaining the original idea API and its string-record behavior. */
public final class BanDurationReview {
 private final List<String> records=new ArrayList<String>();private boolean enabled=true;
 private final BanDurationReviewService reviewService;
 public BanDurationReview(){this.reviewService=new BanDurationReviewService(BanDurationReviewSettings.defaults(),new BanDurationReviewValidator(),BanDurationGuidelineSet.empty(),new InMemoryBanDurationReviewHistory(1000));}
 public void addRecord(String record){if(record!=null&&!record.trim().isEmpty())records.add(record);}
 public List<String> getRecords(){return Collections.unmodifiableList(new ArrayList<String>(records));}
 public boolean isEnabled(){return enabled;}public void setEnabled(boolean enabled){this.enabled=enabled;}public void clear(){records.clear();}
 public BanDurationReviewService getReviewService(){return reviewService;}
}
