package com.alpharip.staffmod.Prototypes.AimAnalyzer;

import java.util.List;

/** Replaceable storage boundary for aim samples. */
public interface AimRepository {
    boolean add(AimSample sample);
    List<AimSample> snapshot();
    int size();
    void clear();
}