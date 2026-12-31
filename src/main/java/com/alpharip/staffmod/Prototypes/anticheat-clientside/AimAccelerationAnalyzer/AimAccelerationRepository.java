package com.alpharip.staffmod.Prototypes.AimAccelerationAnalyzer;

import java.util.List;
public interface AimAccelerationRepository {
    boolean add(AimAccelerationSample sample, int maximumSamples);
    List<AimAccelerationSample> snapshot();
    void clear();
}
