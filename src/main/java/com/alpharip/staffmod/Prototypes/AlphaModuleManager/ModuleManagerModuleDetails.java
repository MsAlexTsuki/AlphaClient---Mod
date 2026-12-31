package com.alpharip.staffmod.Prototypes.AlphaModuleManager;

public final class ModuleManagerModuleDetails {
    private final ModuleManagerMenuModule module; private final boolean favorite;
    public ModuleManagerModuleDetails(ModuleManagerMenuModule module,boolean favorite){
        if(module==null)throw new IllegalArgumentException("Module is required.");
        this.module=module;this.favorite=favorite;
    }
    public ModuleManagerMenuModule getModule(){return module;}
    public boolean isFavorite(){return favorite;}
    public boolean canToggle(){return module.isAvailable();}
    public boolean canOpenSettings(){return module.isAvailable()&&module.isConfigurable();}
}