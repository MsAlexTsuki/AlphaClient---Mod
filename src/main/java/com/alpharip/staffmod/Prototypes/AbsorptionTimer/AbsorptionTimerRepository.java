package com.alpharip.staffmod.absorptiontimer;

import java.util.List;

public interface AbsorptionTimerRepository {
    AbsorptionTimerEntry get(String effectId);
    boolean put(AbsorptionTimerEntry entry);
    boolean remove(String effectId);
    List<AbsorptionTimerEntry> getAll();
    void clear();
    int size();
}