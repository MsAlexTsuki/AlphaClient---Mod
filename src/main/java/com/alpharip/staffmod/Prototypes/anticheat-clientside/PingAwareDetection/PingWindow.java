package com.alpharip.staffmod.Prototypes.anticheat_clientside.PingAwareDetection;
public final class PingWindow {private final int from,to;public PingWindow(int f,int t){if(f<0||t<f)throw new IllegalArgumentException("Invalid half-open range");from=f;to=t;}public int getFromInclusive(){return from;}public int getToExclusive(){return to;}}
