package com.alpharip.staffmod.Prototypes.AlphaModuleManager;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Menu-extension prototype facade. It does not replace or register live modules. */
public final class AlphaModuleManager {
    private boolean enabled = true;
    private final List<String> records = new ArrayList<String>();
    private final ModuleManagerFavoriteStore favorites = new ModuleManagerFavoriteStore();
    private final ModuleManagerGroupStore groups = new ModuleManagerGroupStore();
    private final ModuleManagerWorkspaceStore workspaces = new ModuleManagerWorkspaceStore();
    private final ModuleManagerMenuController controller =
            new ModuleManagerMenuController(favorites, groups, workspaces);

    public synchronized boolean isEnabled() { return enabled; }
    public synchronized void setEnabled(boolean value) { enabled = value; }
    public synchronized void addRecord(String record) { if (record != null) records.add(record); }
    public synchronized List<String> getRecords() {
        return Collections.unmodifiableList(new ArrayList<String>(records));
    }
    public synchronized void clearRecords() { records.clear(); }
    public ModuleManagerFavoriteStore getFavorites() { return favorites; }
    public ModuleManagerGroupStore getGroups() { return groups; }
    public ModuleManagerWorkspaceStore getWorkspaces() { return workspaces; }
    public ModuleManagerMenuController getController() { return controller; }
}