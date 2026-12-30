package com.alpharip.staffmod.detectioncenter.simulationmode;
/** Feature-specific domain algorithms for DetectionSimulationMode: simulation state-transition validation. */
public final class SimulationModeEngine {
 public boolean canTransition(String current,String next){
 if(current==null||next==null)return false;String a=current.toUpperCase(java.util.Locale.ROOT),b=next.toUpperCase(java.util.Locale.ROOT);
 if(a.equals(b))return true;if("IDLE".equals(a))return "RUNNING".equals(b);if("RUNNING".equals(a))return "PAUSED".equals(b)||"COMPLETED".equals(b)||"CANCELLED".equals(b);if("PAUSED".equals(a))return "RUNNING".equals(b)||"CANCELLED".equals(b);return false;
}
}