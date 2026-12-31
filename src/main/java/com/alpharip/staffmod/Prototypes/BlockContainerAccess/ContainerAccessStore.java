package com.alpharip.staffmod.prototypes.blockcontaineraccess;
public interface ContainerAccessStore {
    void save(ContainerAccessSnapshot snapshot);
    ContainerAccessSnapshot load();
    void clear();
}
