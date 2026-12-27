package com.alpharip.staffmod.Prototypes.AimChangeAnalyzer;
import java.util.ArrayList; import java.util.Collections; import java.util.List;
/** Returns the newest N observations from a chronological sequence. */
public final class AimChangeWindow {
 private AimChangeWindow(){}
 public static List<AimChangeSample> latest(List<AimChangeSample> samples,int limit){if(samples==null||limit<1)return Collections.emptyList();int start=Math.max(0,samples.size()-limit);return Collections.unmodifiableList(new ArrayList<AimChangeSample>(samples.subList(start,samples.size())));}
}