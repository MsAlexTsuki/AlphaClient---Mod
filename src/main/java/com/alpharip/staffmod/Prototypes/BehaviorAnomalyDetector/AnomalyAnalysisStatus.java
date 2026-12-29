package com.alpharip.staffmod.behavioranomalydetector;
/** Analysis state; out-of-range means only a configured numeric boundary was crossed. */
public enum AnomalyAnalysisStatus{INVALID_INPUT,NO_CONFIGURED_METRICS,NO_OBSERVATIONS,WITHIN_EXPECTED_RANGES,OUTSIDE_EXPECTED_RANGES}