package com.alpharip.staffmod.cpstestwithhistory;

/**
 * Narrow input boundary for a future mouse-event integration.
 * The caller must invoke onClick for accepted physical click events.
 */
public final class CpsTestInputAdapter {
    private final CpsTestService service;

    public CpsTestInputAdapter(CpsTestService service) {
        if (service == null) {
            throw new IllegalArgumentException("Service must not be null.");
        }
        this.service = service;
    }

    public CpsTestOperationResult onClick() {
        return service.recordClick();
    }
}
