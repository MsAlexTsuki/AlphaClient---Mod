package com.alpharip.staffmod.Prototypes.anticheat_clientside.PacketTimingAnalyzer;
public final class PacketTimingWindow {private final int start,end;public PacketTimingWindow(int s,int e){if(s<0||e<s)throw new IllegalArgumentException("Invalid range");start=s;end=e;}public int getStartInclusive(){return start;}public int getEndExclusive(){return end;}}
