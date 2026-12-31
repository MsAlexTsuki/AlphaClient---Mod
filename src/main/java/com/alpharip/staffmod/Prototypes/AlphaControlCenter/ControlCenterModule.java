package com.alpharip.staffmod.Prototypes.AlphaControlCenter;

/** Immutable descriptor and mutable desired state for one registered control. */
public final class ControlCenterModule {
    private final String id, name, description;
    private final ControlCenterCategory category;
    private final boolean configurable;
    private boolean enabled, available;
    private String error;

    public ControlCenterModule(String id, String name, String description,
            ControlCenterCategory category, boolean available, boolean enabled, boolean configurable) {
        if (id == null || id.trim().isEmpty()) throw new IllegalArgumentException("Module ID is required.");
        if (name == null || name.trim().isEmpty()) throw new IllegalArgumentException("Module name is required.");
        if (category == null) throw new IllegalArgumentException("Category is required.");
        this.id=id; this.name=name; this.description=description==null?"":description;
        this.category=category; this.available=available; this.enabled=available&&enabled;
        this.configurable=configurable; this.error="";
    }
    public String getId(){return id;} public String getName(){return name;}
    public String getDescription(){return description;} public ControlCenterCategory getCategory(){return category;}
    public synchronized boolean isConfigurable(){return configurable;}
    public synchronized boolean isEnabled(){return enabled;}
    public synchronized boolean isAvailable(){return available;}
    public synchronized String getError(){return error;}
    public synchronized ControlCenterModuleStatus getStatus(){
        if(!available)return ControlCenterModuleStatus.UNAVAILABLE;
        if(!error.isEmpty())return ControlCenterModuleStatus.ERROR;
        return enabled?ControlCenterModuleStatus.ENABLED:ControlCenterModuleStatus.DISABLED;
    }
    synchronized void setEnabled(boolean value){if(!available)throw new IllegalStateException("Module is unavailable.");enabled=value;error="";}
    synchronized void setAvailable(boolean value){available=value;if(!value)enabled=false;}
    synchronized void setError(String value){error=value==null?"":value;}
}
