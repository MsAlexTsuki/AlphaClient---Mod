package com.alpharip.staffmod.Prototypes.AlphaModuleManager;

/** Presentation preferences for the manager panel only. */
public final class ModuleManagerLayoutSettings {
    private final boolean compactRows,showDescriptions,showStatusCounts;
    private final int pageSize;
    public ModuleManagerLayoutSettings(boolean compactRows,boolean showDescriptions,
            boolean showStatusCounts,int pageSize){
        this.compactRows=compactRows;this.showDescriptions=showDescriptions;
        this.showStatusCounts=showStatusCounts;this.pageSize=Math.max(4,Math.min(60,pageSize));
    }
    public boolean isCompactRows(){return compactRows;}
    public boolean isShowDescriptions(){return showDescriptions;}
    public boolean isShowStatusCounts(){return showStatusCounts;}
    public int getPageSize(){return pageSize;}
    public static ModuleManagerLayoutSettings defaults(){return new ModuleManagerLayoutSettings(false,true,true,12);}
}