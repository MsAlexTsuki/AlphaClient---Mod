package com.alpharip.staffmod.prototypes.blockitemdrop;
public interface DropConfigStore {
    DropSettings load();
    void save(DropSettings settings);
}
