package com.alpharip.staffmod.Prototypes.BiomeSpecificAmbientMusic;
/** Synchronized process-local store; does not persist across restarts. */
public final class InMemoryBiomeMusicStore implements BiomeMusicStore {private BiomeMusicSnapshot latest;public synchronized void save(BiomeMusicSnapshot snapshot){latest=snapshot;}public synchronized BiomeMusicSnapshot loadLatest(){return latest;}}