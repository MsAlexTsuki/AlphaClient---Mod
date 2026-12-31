package com.alpharip.staffmod.clickburstanalyzer;

import java.util.ArrayList; import java.util.Collections; import java.util.List;
/** Immutable qualifying windows and the thresholds used to find them. */
public final class ClickBurstDetection {
 private final List<ClickBurstWindow> windows; private final long windowMillis; private final int minimumClicks; private final double minimumCps;
 public ClickBurstDetection(List<ClickBurstWindow> w,long window,int clicks,double cps){windows=Collections.unmodifiableList(new ArrayList<ClickBurstWindow>(w));windowMillis=window;minimumClicks=clicks;minimumCps=cps;}
 public List<ClickBurstWindow> getWindows(){return windows;} public int getBurstCount(){return windows.size();} public boolean hasBursts(){return !windows.isEmpty();} public long getWindowMillis(){return windowMillis;} public int getMinimumClicks(){return minimumClicks;} public double getMinimumCps(){return minimumCps;}
}
