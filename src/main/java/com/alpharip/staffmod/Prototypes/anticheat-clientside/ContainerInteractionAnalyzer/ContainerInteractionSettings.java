package com.alpharip.staffmod.prototypes.anticheat.containerinteraction;
/** Bounded analysis settings; thresholds describe activity and do not classify cheating. */
public final class ContainerInteractionSettings {private final int maximumActions;private final long rapidIntervalMillis,burstWindowMillis;
 public ContainerInteractionSettings(int maximumActions,long rapidIntervalMillis,long burstWindowMillis){if(maximumActions<1||rapidIntervalMillis<0||burstWindowMillis<1)throw new IllegalArgumentException("Invalid interaction settings.");this.maximumActions=maximumActions;this.rapidIntervalMillis=rapidIntervalMillis;this.burstWindowMillis=burstWindowMillis;}
 public static ContainerInteractionSettings defaults(){return new ContainerInteractionSettings(20000,100L,1000L);}
 public int getMaximumActions(){return maximumActions;}public long getRapidIntervalMillis(){return rapidIntervalMillis;}public long getBurstWindowMillis(){return burstWindowMillis;}
}