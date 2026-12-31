package com.alpharip.staffmod.aimsequenceanalyzer;
/** Optional inclusive timestamp bounds. */
public final class AimSequenceQuery {
 private final Long fromMillis,toMillis;
 public AimSequenceQuery(Long fromMillis,Long toMillis){if(fromMillis!=null&&fromMillis<0||toMillis!=null&&toMillis<0)throw new IllegalArgumentException("Invalid time bound");if(fromMillis!=null&&toMillis!=null&&fromMillis>toMillis)throw new IllegalArgumentException("Start exceeds end");this.fromMillis=fromMillis;this.toMillis=toMillis;}
 public static AimSequenceQuery all(){return new AimSequenceQuery(null,null);} public Long getFromMillis(){return fromMillis;} public Long getToMillis(){return toMillis;}
}