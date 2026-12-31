package com.alpharip.staffmod.Prototypes.PlayerPingViewer.logic;
public final class RefreshTimer {
    private final int interval;private int ticks;
    public RefreshTimer(int interval){if(interval<1)throw new IllegalArgumentException("interval must be positive");this.interval=interval;}
    public boolean tick(){if(++ticks<interval)return false;ticks=0;return true;}
}
