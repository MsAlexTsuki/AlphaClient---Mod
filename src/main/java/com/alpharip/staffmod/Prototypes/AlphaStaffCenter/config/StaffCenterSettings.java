package com.alpharip.staffmod.Prototypes.AlphaStaffCenter.config;

/** Local presentation preferences for the future Staff Center host. */
public final class StaffCenterSettings {
    private boolean showUnavailablePanels = true;
    private boolean rememberLastWorkspace = true;
    private int maximumRecentWorkspaces = 8;
    public synchronized boolean isShowUnavailablePanels() { return showUnavailablePanels; }
    public synchronized void setShowUnavailablePanels(boolean value) { showUnavailablePanels = value; }
    public synchronized boolean isRememberLastWorkspace() { return rememberLastWorkspace; }
    public synchronized void setRememberLastWorkspace(boolean value) { rememberLastWorkspace = value; }
    public synchronized int getMaximumRecentWorkspaces() { return maximumRecentWorkspaces; }
    public synchronized void setMaximumRecentWorkspaces(int value) {
        if (value < 0 || value > 100) throw new IllegalArgumentException("maximumRecentWorkspaces must be between 0 and 100");
        maximumRecentWorkspaces = value;
    }
}