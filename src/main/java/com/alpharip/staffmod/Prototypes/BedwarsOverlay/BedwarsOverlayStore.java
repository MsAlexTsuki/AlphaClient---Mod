package com.alpharip.staffmod.Prototypes.BedwarsOverlay;
public interface BedwarsOverlayStore {
    void save(BedwarsOverlaySnapshot snapshot);
    BedwarsOverlaySnapshot loadLatest();
    void clear();
}
