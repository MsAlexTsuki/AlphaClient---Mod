package com.alpharip.staffmod.prototypes.blockstateviewer;

/** Case-insensitive free-text query over registry ID, display name and property names/values. */
public final class BlockStateQuery {
    private final String text;
    public BlockStateQuery(String text){this.text=text==null?"":text.trim().toLowerCase(java.util.Locale.ROOT);}
    public String getText(){return text;} public boolean isEmpty(){return text.isEmpty();}
    public boolean matches(BlockStateSnapshot state){
        if(isEmpty())return true;
        if(state.getRegistryId().toLowerCase(java.util.Locale.ROOT).contains(text)||state.getDisplayName().toLowerCase(java.util.Locale.ROOT).contains(text))return true;
        for(BlockStateProperty p:state.getProperties())if(p.getName().toLowerCase(java.util.Locale.ROOT).contains(text)||p.getValue().toLowerCase(java.util.Locale.ROOT).contains(text))return true;
        return false;
    }
}
