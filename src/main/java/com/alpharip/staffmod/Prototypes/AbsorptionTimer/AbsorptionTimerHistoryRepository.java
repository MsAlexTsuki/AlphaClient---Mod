package com.alpharip.staffmod.absorptiontimer;

import java.util.List;

public interface AbsorptionTimerHistoryRepository {
    void add(AbsorptionTimerRecord record, int capacity);
    List<AbsorptionTimerRecord> getAll();
    void clear();
}