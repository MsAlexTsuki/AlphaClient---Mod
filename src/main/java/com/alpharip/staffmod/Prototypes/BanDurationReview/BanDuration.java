package com.alpharip.staffmod.Prototypes.BanDurationReview;
public final class BanDuration {
 private final boolean permanent; private final long seconds;
 private BanDuration(boolean permanent,long seconds){this.permanent=permanent;this.seconds=seconds;}
 public static BanDuration permanent(){return new BanDuration(true,0L);}
 public static BanDuration temporary(long seconds){if(seconds<=0L)throw new IllegalArgumentException("Temporary duration must be positive.");return new BanDuration(false,seconds);}
 public boolean isPermanent(){return permanent;} public long getSeconds(){return seconds;}
 public String format(){return permanent?"Permanent":seconds+" seconds";}
 @Override public boolean equals(Object o){if(this==o)return true;if(!(o instanceof BanDuration))return false;BanDuration d=(BanDuration)o;return permanent==d.permanent&&seconds==d.seconds;}
 @Override public int hashCode(){return (int)(seconds^(seconds>>>32))+(permanent?31:0);}
 @Override public String toString(){return format();}
}
