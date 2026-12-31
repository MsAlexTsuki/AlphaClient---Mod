package com.alpharip.staffmod.Prototypes.BanDurationReview;
import java.util.List;
public interface BanDurationReviewHistory {void add(BanDurationReviewEntry entry);List<BanDurationReviewEntry> snapshot();void clear();}
