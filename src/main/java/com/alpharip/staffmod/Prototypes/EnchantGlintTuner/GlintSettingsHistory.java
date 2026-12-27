package com.alpharip.staffmod.prototypes.enchantglinttuner;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public final class GlintSettingsHistory {
    private final int limit;
    private final List<GlintSettingsSnapshot> entries = new ArrayList<GlintSettingsSnapshot>();
    public GlintSettingsHistory(int limit) { this.limit=Math.max(1, limit); }
    public void add(GlintSettingsSnapshot snapshot) {
        if(snapshot == null) return;
        entries.add(snapshot);
        while(entries.size()>limit) entries.remove(0);
    }
    public List<GlintSettingsSnapshot> snapshot() {
        return Collections.unmodifiableList(new ArrayList<GlintSettingsSnapshot>(entries));
    }
    public int size() { return entries.size(); }
    public void clear() { entries.clear(); }
}
