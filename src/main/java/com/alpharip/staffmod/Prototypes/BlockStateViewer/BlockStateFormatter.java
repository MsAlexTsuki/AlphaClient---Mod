package com.alpharip.staffmod.prototypes.blockstateviewer;

/** Human-readable representation respecting the configured display switches. */
public final class BlockStateFormatter {
    public String format(BlockStateSnapshot state,BlockStateSettings settings){
        if(state==null||settings==null)throw new IllegalArgumentException("state and settings are required");
        StringBuilder out=new StringBuilder(state.getDisplayName().isEmpty()?state.getRegistryId():state.getDisplayName());
        out.append(" [").append(state.getRegistryId()).append("]");
        if(settings.showPosition())out.append("\nPosition: ").append(state.getPosition());
        if(settings.showMetadata())out.append("\nMetadata: ").append(state.getMetadata());
        if(settings.showHardness())out.append("\nHardness: ").append(state.getHardness());
        if(settings.showLight())out.append("\nLight: ").append(state.getLight()).append("/15");
        if(settings.showProperties()){
            out.append("\nProperties:");
            int count=0;for(BlockStateProperty property:state.getProperties()){if(count++>=settings.getMaxProperties())break;out.append("\n - ").append(property);}
            if(state.getProperties().isEmpty())out.append(" none exposed");
        }
        return out.toString();
    }
}
