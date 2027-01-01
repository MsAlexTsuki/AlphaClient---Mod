package com.alpharip.staffmod.cpstestwithhistory;

/** Default wall-clock implementation used by the standalone prototype. */
public final class SystemCpsTestClock implements CpsTestClock {
    @Override
    public long currentTimeMillis() {
        return System.currentTimeMillis();
    }
}
