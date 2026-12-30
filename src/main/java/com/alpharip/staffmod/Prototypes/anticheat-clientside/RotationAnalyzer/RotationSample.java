package com.alpharip.staffmod.Prototypes.anticheat_clientside.RotationAnalyzer;
/** Indexed view of one recorded delta; magnitude is descriptive only. */
public final class RotationSample {
 private final int index;private final long timestampMillis;private final float yawDelta,pitchDelta;private final double magnitude;
 public RotationSample(int index,RotationAnalyzer.Delta d){this.index=index;timestampMillis=d.getTimestampMillis();yawDelta=d.getYawDelta();pitchDelta=d.getPitchDelta();magnitude=Math.sqrt((double)yawDelta*yawDelta+(double)pitchDelta*pitchDelta);}
 public int getIndex(){return index;}public long getTimestampMillis(){return timestampMillis;}public float getYawDelta(){return yawDelta;}public float getPitchDelta(){return pitchDelta;}public double getMagnitude(){return magnitude;}
}