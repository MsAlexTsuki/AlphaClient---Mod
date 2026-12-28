package com.alpharip.staffmod.Prototypes.AimDecelerationAnalyzer;
import java.util.List;
/** Storage boundary for caller-supplied angular-velocity samples. */
public interface AimVelocityRepository {
 boolean add(AimVelocitySample sample); List<AimVelocitySample> snapshot(); int size(); void clear();
}