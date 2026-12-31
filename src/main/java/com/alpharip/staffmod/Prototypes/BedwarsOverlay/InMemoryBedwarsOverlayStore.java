package com.alpharip.staffmod.Prototypes.BedwarsOverlay;
/** Process-local store; data is lost when the process ends. */
public final class InMemoryBedwarsOverlayStore implements BedwarsOverlayStore {
    private BedwarsOverlaySnapshot latest;
    public synchronized void save(BedwarsOverlaySnapshot s) {
        latest=s;
    }
    public synchronized BedwarsOverlaySnapshot loadLatest() {
        return latest;
    }
    public synchronized void clear() {
        latest=null;
    }
}
