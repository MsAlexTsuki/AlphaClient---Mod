package com.alpharip.staffmod.prototypes.blockstateviewer;

/** Immutable viewer presentation and history settings. */
public final class BlockStateSettings {
    private final boolean enabled,showPosition,showMetadata,showHardness,showLight,showProperties,recordHistory;
    private final int historyLimit,maxProperties;
    public BlockStateSettings(boolean enabled,boolean showPosition,boolean showMetadata,boolean showHardness,boolean showLight,
            boolean showProperties,boolean recordHistory,int historyLimit,int maxProperties){
        if(historyLimit<1||maxProperties<1)throw new IllegalArgumentException("limits must be positive");
        this.enabled=enabled;this.showPosition=showPosition;this.showMetadata=showMetadata;this.showHardness=showHardness;
        this.showLight=showLight;this.showProperties=showProperties;this.recordHistory=recordHistory;this.historyLimit=historyLimit;this.maxProperties=maxProperties;
    }
    public static BlockStateSettings defaults(){return new BlockStateSettings(true,true,true,true,true,true,true,100,64);}
    public boolean isEnabled(){return enabled;} public boolean showPosition(){return showPosition;}
    public boolean showMetadata(){return showMetadata;} public boolean showHardness(){return showHardness;}
    public boolean showLight(){return showLight;} public boolean showProperties(){return showProperties;}
    public boolean recordHistory(){return recordHistory;} public int getHistoryLimit(){return historyLimit;} public int getMaxProperties(){return maxProperties;}
}
