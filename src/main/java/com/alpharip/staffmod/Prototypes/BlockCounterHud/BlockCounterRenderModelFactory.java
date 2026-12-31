package com.alpharip.staffmod.prototypes.blockcounterhud;
import java.util.*;
public final class BlockCounterRenderModelFactory {
    public BlockCounterRenderModel create(BlockCounterAggregate a, BlockCounterSettings s, int screenW, int screenH, int textW, int lineH, boolean debug) {
        if(s==null||!s.isEnabled()||s.hideInDebug()&&debug||a==null||a.getTotalItems()==0&&!s.showZero())return new BlockCounterRenderModel(Collections.<BlockCounterRenderRow>emptyList(), 0, 0, 0, 0, false);
        List<BlockCounterRenderRow>rows=new ArrayList<BlockCounterRenderRow>();
        for(BlockCounterLine l:new BlockCounterFormatter().format(a, s)) {
            if(rows.size()>=s.getMaxLines())break;
            boolean warning=s.getWarningThreshold()>0&&l.getCount()<=s.getWarningThreshold();
            rows.add(new BlockCounterRenderRow(l.getLabel()+": "+l.getCount(), warning?BlockCounterColor.warning().getArgb():s.getColor().getArgb(), warning));
        }
        int x=s.getX(), y=s.getY();
        if(s.getPosition()==BlockCounterPosition.TOP_RIGHT||s.getPosition()==BlockCounterPosition.BOTTOM_RIGHT||s.getPosition()==BlockCounterPosition.CENTER_RIGHT)x=Math.max(0, screenW-textW-s.getX());
        if(s.getPosition()==BlockCounterPosition.TOP_CENTER||s.getPosition()==BlockCounterPosition.BOTTOM_CENTER)x=Math.max(0, (screenW-textW)/2);
        if(s.getPosition()==BlockCounterPosition.BOTTOM_LEFT||s.getPosition()==BlockCounterPosition.BOTTOM_CENTER||s.getPosition()==BlockCounterPosition.BOTTOM_RIGHT)y=Math.max(0, screenH-rows.size()*lineH-s.getY());
        return new BlockCounterRenderModel(rows, x, y, textW, rows.size()*lineH, true);
    }
}
