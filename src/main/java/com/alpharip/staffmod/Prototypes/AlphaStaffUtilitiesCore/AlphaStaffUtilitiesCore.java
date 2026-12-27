package com.alpharip.staffmod.Prototypes.AlphaStaffUtilitiesCore;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Shared local foundation for independently registered StaffOps utility modules. */
public final class AlphaStaffUtilitiesCore {
    private boolean enabled;
    private final List<String> entries = new ArrayList<String>();
    private final UtilityModuleRegistry registry = new UtilityModuleRegistry();
    private final UtilityCoreService service = new UtilityCoreService(registry);

    public synchronized boolean isEnabled() { return enabled; }
    public synchronized void setEnabled(boolean value) { enabled = value; }
    public synchronized void addEntry(String entry) {
        if (entry != null && !entry.trim().isEmpty()) entries.add(entry.trim());
    }
    public synchronized List<String> getEntries() {
        return Collections.unmodifiableList(new ArrayList<String>(entries));
    }
    public synchronized void clearEntries() { entries.clear(); }
    public UtilityModuleRegistry getRegistry() { return registry; }
    public UtilityCoreService getService() { return service; }
}
