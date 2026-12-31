package com.alpharip.staffmod.prototypes.borderlessfullscreen;

/** Explicit recovery operation that restores a previously captured state. */
public final class WindowRecoveryService {
    private final WindowBackend backend;

    public WindowRecoveryService(WindowBackend backend) {
        if (backend == null) {
            throw new IllegalArgumentException("backend is required");
        }
        this.backend = backend;
    }

    public boolean restore(WindowState knownGoodState) {
        return knownGoodState != null && backend.restore(knownGoodState);
    }
}
