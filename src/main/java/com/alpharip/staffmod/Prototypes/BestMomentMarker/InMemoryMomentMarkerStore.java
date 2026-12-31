package com.alpharip.staffmod.Prototypes.BestMomentMarker;
/** Synchronized process-local storage; it is not persistent across restarts. */
public final class InMemoryMomentMarkerStore implements MomentMarkerStore {
    private MomentMarkerSnapshot latest;
    public synchronized void save(MomentMarkerSnapshot s) {
        latest=s;
    }
    public synchronized MomentMarkerSnapshot loadLatest() {
        return latest;
    }
    public synchronized void clear() {
        latest=null;
    }
}
