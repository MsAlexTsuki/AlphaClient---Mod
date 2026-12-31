package com.alpharip.staffmod.Prototypes.anticheat_clientside.PacketBurstDetector;
/** Optional inclusive packet-count range and threshold-outcome filter. */
public final class PacketBurstQuery {
 private final Integer minimum,maximum;private final Boolean exceeded;
 public PacketBurstQuery(Integer minimum,Integer maximum,Boolean exceeded){if(minimum!=null&&minimum<0||maximum!=null&&maximum<0)throw new IllegalArgumentException("Packet-count bounds cannot be negative.");if(minimum!=null&&maximum!=null&&minimum>maximum)throw new IllegalArgumentException("Minimum exceeds maximum.");this.minimum=minimum;this.maximum=maximum;this.exceeded=exceeded;}
 public Integer getMinimum(){return minimum;}public Integer getMaximum(){return maximum;}public Boolean getExceeded(){return exceeded;}
}