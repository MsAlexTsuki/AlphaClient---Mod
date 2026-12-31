package com.alpharip.staffmod.prototypes.blockinteractions;
public interface InteractionConfigStore {
    InteractionSettings load();
    void save(InteractionSettings settings);
}
