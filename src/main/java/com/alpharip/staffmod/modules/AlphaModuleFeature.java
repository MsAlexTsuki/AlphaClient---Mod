// --- Made By MsAlexTsuki ---
package com.alpharip.staffmod.modules;

import com.alpharip.staffmod.permissions.PermissionService;
import com.alpharip.staffmod.profile.ModuleProfileManager;

/** Permission tier for a feature inside a module, independent of module visibility. */
public final class AlphaModuleFeature {
    private final String id;
    private final String name;
    private final String description;
    private final PermissionService.Rank requiredRank;
    private final boolean implemented;

    public AlphaModuleFeature(String id, String name, String description,
                              PermissionService.Rank requiredRank, boolean implemented) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.requiredRank = requiredRank;
        this.implemented = implemented;
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public String getDescription() { return description; }
    public PermissionService.Rank getRequiredRank() { return requiredRank; }
    public boolean isImplemented() { return implemented; }
    /** Saved preference in the currently selected AlphaClient profile. */
    public boolean isConfiguredEnabled() {
        return ModuleProfileManager.getSelectedModuleEnabled(id, false);
    }
    /** Effective state also respects this feature's existing rank requirement. */
    public boolean isEnabled() {
        return implemented && isAvailable() && isConfiguredEnabled();
    }
    /** Store this feature toggle in the currently selected profile. */
    public void setEnabled(boolean enabled) {
        if (!implemented || (enabled && !isAvailable())) return;
        ModuleProfileManager.setSelectedModuleEnabled(id, enabled);
    }
    public boolean isAvailable() {
        if (!implemented) return false;
        Boolean explicit = PermissionService.getCommandPermissionOverride("feature." + id);
        return explicit == null ? PermissionService.hasAccess(requiredRank) : explicit.booleanValue();
    }
    public String getStatusLabel() {
        if (!PermissionService.hasAccess(requiredRank)) return "LOCKED";
        return implemented ? "AVAILABLE" : "COMING SOON";
    }
}