package com.alpharip.staffmod.chatmanager;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Immutable diagnostic view of current registry and event retention. */
public final class ChatManagerDiagnostics {
    private final int registeredModules;
    private final int enabledModules;
    private final int disabledModules;
    private final int retainedEvents;
    private final List<String> moduleIds;
    public ChatManagerDiagnostics(int registered, int enabled, int disabled, int retained, List<String> ids) {
        registeredModules = registered;
        enabledModules = enabled;
        disabledModules = disabled;
        retainedEvents = retained;
        moduleIds = Collections.unmodifiableList(new ArrayList<String>(ids));
    }
    public int getRegisteredModules() { return registeredModules; }
    public int getEnabledModules() { return enabledModules; }
    public int getDisabledModules() { return disabledModules; }
    public int getRetainedEvents() { return retainedEvents; }
    public List<String> getModuleIds() { return moduleIds; }
}