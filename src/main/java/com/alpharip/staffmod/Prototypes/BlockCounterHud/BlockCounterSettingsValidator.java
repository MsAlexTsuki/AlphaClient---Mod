package com.alpharip.staffmod.prototypes.blockcounterhud;
import java.util.*;
public final class BlockCounterSettingsValidator {
    public BlockCounterValidation validate(BlockCounterSettings s) {
        List<String>e=new ArrayList<String>(), w=new ArrayList<String>();
        if(s==null) {
            e.add("Settings are required.");
            return new BlockCounterValidation(e, w);
        }
        if(s.getMaxLines()<1||s.getMaxLines()>100)e.add("Maximum lines must be between 1 and 100.");
        if(s.getRefreshTicks()<1||s.getRefreshTicks()>1200)e.add("Refresh interval must be between 1 and 1200 ticks.");
        if(s.getWarningThreshold()<0)e.add("Warning threshold cannot be negative.");
        if(s.getPosition()==null||s.getMode()==null||s.getSort()==null||s.getColor()==null||s.getFilter()==null)e.add("Position, mode, sort, color, and filter are required.");
        if(s.getX()<0||s.getY()<0)w.add("Negative coordinates are not supported by the standard HUD layout.");
        return new BlockCounterValidation(e, w);
    }
}
