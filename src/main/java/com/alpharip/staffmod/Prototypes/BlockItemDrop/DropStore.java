package com.alpharip.staffmod.prototypes.blockitemdrop;
public interface DropStore {
    void save(DropSnapshot s);
    DropSnapshot load();
}
