package com.alpharip.staffmod.prototypes.damagenumbers;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public final class DamageNumberService {
    private final DamageNumberConfig config;
    private final DamageNumberHistory history;
    public DamageNumberService(DamageNumberConfig config, DamageNumberHistory history) {
        if (config == null || history == null) throw new IllegalArgumentException("dependencies must not be null");
        this.config=config; this.history=history;
    }
    public boolean record(DamageNumberEvent event) {
        if (!DamageNumberValidator.isValid(event)) return false;
        history.add(new DamageNumber(event));
        return true;
    }
    public List<DamageNumber> getVisible(long now) {
        List<DamageNumber> visible = new ArrayList<DamageNumber>();
        for (DamageNumber n : history.snapshot())
            if (!n.isExpired(now, config.getLifetimeMillis())) visible.add(n);
        return visible;
    }
    public void pruneExpired(long now) {
        List<DamageNumber> current = history.snapshot();
        history.clear();
        for (DamageNumber n : current)
            if (!n.isExpired(now, config.getLifetimeMillis())) history.add(n);
    }
    public void clear() { history.clear(); }
    public DamageNumberConfig getConfig() { return config; }
    public DamageNumberHistory getHistory() { return history; }
}