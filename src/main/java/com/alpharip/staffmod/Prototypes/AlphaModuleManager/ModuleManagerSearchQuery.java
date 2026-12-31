package com.alpharip.staffmod.Prototypes.AlphaModuleManager;

/** Search and filtering layered on top of the existing menu's module list. */
public final class ModuleManagerSearchQuery {
    private final String text, category;
    private final ModuleManagerStatusFilter status;
    public ModuleManagerSearchQuery(String text,String category,ModuleManagerStatusFilter status){
        this.text=text==null?"":text.trim().toLowerCase(java.util.Locale.ROOT);
        this.category=category==null?"":category.trim();
        this.status=status==null?ModuleManagerStatusFilter.ALL:status;
    }
    public static ModuleManagerSearchQuery all(){return new ModuleManagerSearchQuery("","",ModuleManagerStatusFilter.ALL);}
    public boolean matches(ModuleManagerMenuModule m){
        if(m==null)return false;
        if(!text.isEmpty()&&!m.getName().toLowerCase(java.util.Locale.ROOT).contains(text)
                &&!m.getId().toLowerCase(java.util.Locale.ROOT).contains(text)
                &&!m.getDescription().toLowerCase(java.util.Locale.ROOT).contains(text))return false;
        if(!category.isEmpty()&&!category.equalsIgnoreCase(m.getCategory()))return false;
        switch(status){
            case ENABLED:return m.isAvailable()&&m.isEnabled();
            case DISABLED:return m.isAvailable()&&!m.isEnabled();
            case UNAVAILABLE:return !m.isAvailable();
            case CONFIGURABLE:return m.isAvailable()&&m.isConfigurable();
            default:return true;
        }
    }
    public String getText(){return text;} public String getCategory(){return category;}
    public ModuleManagerStatusFilter getStatus(){return status;}
}