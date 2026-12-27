package com.alpharip.staffmod.prototypes.damagenumbers;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public final class DamageNumberHistory {
    private final int limit;
    private final List<DamageNumber> entries = new ArrayList<DamageNumber>();
    public DamageNumberHistory(int limit) { this.limit = Math.max(1, limit); }
    public synchronized void add(DamageNumber number) {
        entries.add(number);
        while (entries.size() > limit) entries.remove(0);
    }
    public synchronized List<DamageNumber> snapshot() {
        return Collections.unmodifiableList(new ArrayList<DamageNumber>(entries));
    }
    public synchronized void clear() { entries.clear(); }
    public synchronized int size() { return entries.size(); }
}