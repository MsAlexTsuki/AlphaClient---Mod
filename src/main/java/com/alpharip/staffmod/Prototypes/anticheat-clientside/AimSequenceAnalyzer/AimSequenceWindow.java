package com.alpharip.staffmod.aimsequenceanalyzer;
import java.util.ArrayList; import java.util.Collections; import java.util.List;
/** Selects the latest N points without reordering. */
public final class AimSequenceWindow {
 private AimSequenceWindow(){}
 public static List<AimSequencePoint> latest(List<AimSequencePoint> points,int limit){if(points==null||limit<1)return Collections.emptyList();int start=Math.max(0,points.size()-limit);return Collections.unmodifiableList(new ArrayList<AimSequencePoint>(points.subList(start,points.size())));}
}