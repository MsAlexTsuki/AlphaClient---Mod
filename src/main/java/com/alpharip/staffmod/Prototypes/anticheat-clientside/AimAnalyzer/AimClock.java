package com.alpharip.staffmod.Prototypes.AimAnalyzer;

/** Injectable time source for samples created without an explicit timestamp. */
public interface AimClock { long currentTimeMillis(); }