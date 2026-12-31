package com.alpharip.staffmod.Prototypes.AimDecelerationAnalyzer;
import java.util.ArrayList; import java.util.Collections; import java.util.List;
/** Selects the newest N samples from a chronological sequence. */
public final class AimVelocityWindow {
 private AimVelocityWindow(){}
 public static List<AimVelocitySample> latest(List<AimVelocitySample> samples,int limit){if(samples==null||limit<1)return Collections.emptyList();int start=Math.max(0,samples.size()-limit);return Collections.unmodifiableList(new ArrayList<AimVelocitySample>(samples.subList(start,samples.size())));}
}