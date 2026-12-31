package com.alpharip.staffmod.prototypes.blockinteractions;
public interface InteractionStore {
    void save(InteractionSnapshot s);
    InteractionSnapshot load();
}
