package com.alpharip.staffmod.Prototypes.AlphaModuleManager;

/** Immutable read model for a module already known to AlphaClient. */
public final class ModuleManagerMenuModule {
    private final String id, name, description, category, status;
    private final boolean enabled, available, configurable;
    public ModuleManagerMenuModule(String id, String name, String description, String category,
            String status, boolean enabled, boolean available, boolean configurable) {
        if (id == null || id.trim().isEmpty()) throw new IllegalArgumentException("Module ID is required.");
        this.id=id; this.name=name==null?id:name; this.description=description==null?"":description;
        this.category=category==null?"Uncategorized":category; this.status=status==null?"UNKNOWN":status;
        this.enabled=enabled; this.available=available; this.configurable=configurable;
    }
    public String getId(){return id;} public String getName(){return name;}
    public String getDescription(){return description;} public String getCategory(){return category;}
    public String getStatus(){return status;} public boolean isEnabled(){return enabled;}
    public boolean isAvailable(){return available;} public boolean isConfigurable(){return configurable;}
}