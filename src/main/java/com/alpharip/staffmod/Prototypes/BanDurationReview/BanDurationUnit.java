package com.alpharip.staffmod.Prototypes.BanDurationReview;
public enum BanDurationUnit {
 SECONDS(1L),MINUTES(60L),HOURS(3600L),DAYS(86400L),WEEKS(604800L);
 private final long seconds; BanDurationUnit(long seconds){this.seconds=seconds;}
 public long toSeconds(long amount){if(amount<=0L)throw new IllegalArgumentException("Amount must be positive.");return Math.multiplyExact(amount,seconds);}
 public BanDuration toDuration(long amount){return BanDuration.temporary(toSeconds(amount));}
}
