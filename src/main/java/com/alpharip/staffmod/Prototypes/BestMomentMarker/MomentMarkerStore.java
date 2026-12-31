package com.alpharip.staffmod.Prototypes.BestMomentMarker;
public interface MomentMarkerStore {void save(MomentMarkerSnapshot snapshot);MomentMarkerSnapshot loadLatest();void clear();}