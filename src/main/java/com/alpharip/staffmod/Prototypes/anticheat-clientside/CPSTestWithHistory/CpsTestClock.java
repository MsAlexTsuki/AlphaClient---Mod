package com.alpharip.staffmod.cpstestwithhistory;

/** Supplies current-time readings to a CPS test service. */
public interface CpsTestClock {
    long currentTimeMillis();
}
