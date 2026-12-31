package com.alpharip.staffmod.Prototypes.BedwarsOverlay;

/** Process-local store; data is lost when the process ends. */
public final class InMemoryBedwarsOverlayStore implements BedwarsOverlayStore {
    private BedwarsOverlaySnapshot latest;

    @Override
    public synchronized void save(BedwarsOverlaySnapshot snapshot) {
        if (snapshot == null) {
            throw new IllegalArgumentException("Snapshot is required.");
        }
        latest = snapshot;
    }

    @Override
    public synchronized BedwarsOverlaySnapshot loadLatest() {
        return latest;
    }

    @Override
    public synchronized void clear() {
        latest = null;
    }
}
