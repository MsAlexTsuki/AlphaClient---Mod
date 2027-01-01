package com.alpharip.staffmod.cpstestwithhistory;

/** Supplies monotonic-style elapsed-time readings to a CPS test service. */
public interface CpsTestClock {
    long currentTimeMillis();
}
