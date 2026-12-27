package com.alpharip.staffmod.Prototypes.AlphaStaffCenter;

import com.alpharip.staffmod.Prototypes.AlphaStaffCenter.event.StaffCenterEventBus;
import com.alpharip.staffmod.Prototypes.AlphaStaffCenter.registry.StaffPanelRegistry;
import com.alpharip.staffmod.Prototypes.AlphaStaffCenter.registry.StaffWorkspaceRegistry;
import com.alpharip.staffmod.Prototypes.AlphaStaffCenter.service.StaffCenterService;
import com.alpharip.staffmod.Prototypes.AlphaStaffCenter.search.StaffCenterSearchService;
import com.alpharip.staffmod.Prototypes.AlphaStaffCenter.service.StaffNavigationService;
import com.alpharip.staffmod.Prototypes.AlphaStaffCenter.service.StaffPanelCatalogService;
import com.alpharip.staffmod.Prototypes.AlphaStaffCenter.service.StaffWorkspaceService;
import com.alpharip.staffmod.Prototypes.AlphaStaffCenter.storage.InMemoryStaffWorkspaceStore;
import com.alpharip.staffmod.Prototypes.AlphaStaffCenter.config.StaffCenterSettings;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Local workspace shell that organizes existing StaffOps tools without replacing them. */
public final class AlphaStaffCenter {
    private boolean enabled = true;
    private final List<String> entries = new ArrayList<String>();
    private final StaffCenterSettings settings = new StaffCenterSettings();
    private final StaffCenterEventBus events = new StaffCenterEventBus();
    private final StaffWorkspaceRegistry workspaces = new StaffWorkspaceRegistry();
    private final StaffPanelRegistry panels = new StaffPanelRegistry();
    private final InMemoryStaffWorkspaceStore workspaceStore = new InMemoryStaffWorkspaceStore();
    private final StaffWorkspaceService workspaceService = new StaffWorkspaceService(workspaces, workspaceStore, events);
    private final StaffPanelCatalogService panelService = new StaffPanelCatalogService(panels, events);
    private final StaffNavigationService navigationService = new StaffNavigationService(workspaces, panels, events);
    private final StaffCenterSearchService searchService = new StaffCenterSearchService(panels);
    private final StaffCenterService centerService = new StaffCenterService(workspaceService, panelService, navigationService, workspaces, panels, settings);

    public synchronized boolean isEnabled() { return enabled; }
    public synchronized void setEnabled(boolean value) { enabled = value; }
    public synchronized void addEntry(String value) { if (value != null && !value.trim().isEmpty()) entries.add(value); }
    public synchronized List<String> getEntries() { return Collections.unmodifiableList(new ArrayList<String>(entries)); }
    public synchronized void clearEntries() { entries.clear(); }
    public StaffCenterSettings getSettings() { return settings; }
    public StaffCenterEventBus getEvents() { return events; }
    public StaffWorkspaceRegistry getWorkspaces() { return workspaces; }
    public StaffPanelRegistry getPanels() { return panels; }
    public StaffWorkspaceService getWorkspaceService() { return workspaceService; }
    public StaffPanelCatalogService getPanelService() { return panelService; }
    public StaffNavigationService getNavigationService() { return navigationService; }
    public StaffCenterSearchService getSearchService() { return searchService; }
    public StaffCenterService getCenterService() { return centerService; }
}