package com.alpharip.staffmod.Prototypes.BreadcrumbPathRecorder;

/** Default system wall-clock implementation. */
public final class SystemBreadcrumbClock implements BreadcrumbClock {
    public long nowMillis() { return System.currentTimeMillis(); }
}
