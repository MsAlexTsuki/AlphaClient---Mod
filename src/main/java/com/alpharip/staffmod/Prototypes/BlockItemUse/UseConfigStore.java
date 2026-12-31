package com.alpharip.staffmod.prototypes.blockitemuse;
public interface UseConfigStore {
    UseSettings load();
    void save(UseSettings s);
}
