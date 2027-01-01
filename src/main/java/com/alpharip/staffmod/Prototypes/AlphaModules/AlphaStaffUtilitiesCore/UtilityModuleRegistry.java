package com.alpharip.staffmod.Prototypes.AlphaStaffUtilitiesCore;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** Ordered, process-local registry keyed by stable module ID. */
public final class UtilityModuleRegistry {
    private final Map<String, UtilityModule> modules = new LinkedHashMap<String, UtilityModule>();
    public synchronized void register(UtilityModule module) {
        if (module == null || module.getDescriptor() == null) throw new IllegalArgumentException("module and descriptor are required");
        String id = module.getDescriptor().getId();
        if (modules.containsKey(id)) throw new IllegalArgumentException("module already registered: " + id);
        modules.put(id, module);
    }
    public synchronized boolean unregister(String id) { return modules.remove(UtilityText.require(id, "id")) != null; }
    public synchronized UtilityModule get(String id) { return modules.get(id); }
    public synchronized Collection<UtilityModule> getAll() {
        return Collections.unmodifiableList(new ArrayList<UtilityModule>(modules.values()));
    }
    public synchronized int size() { return modules.size(); }
}
