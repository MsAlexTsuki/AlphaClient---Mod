package com.alpharip.staffmod.prototypes.blockstateviewer;

import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

/** Coordinates validation, current selection, history and state comparison. */
public final class BlockStateViewerService {
    private final BlockStateSettings settings;
    private final BlockStateHistoryStore history;
    private final BlockStateValidator validator=new BlockStateValidator();
    private final AtomicLong sequence=new AtomicLong();
    private BlockStateSnapshot current;
    public BlockStateViewerService(BlockStateSettings settings,BlockStateHistoryStore history){
        if(settings==null||history==null)throw new IllegalArgumentException("settings and history are required");
        this.settings=settings;this.history=history;
    }
    public synchronized BlockStateValidation inspect(BlockStateSnapshot snapshot){
        BlockStateValidation result=validator.validate(snapshot,settings);
        if(!result.isValid()||!settings.isEnabled())return result;
        current=snapshot;
        if(settings.recordHistory())history.add(new BlockStateHistoryEntry(sequence.incrementAndGet(),snapshot));
        return result;
    }
    public synchronized BlockStateSnapshot getCurrent(){return current;}
    public List<BlockStateHistoryEntry> getHistory(int limit){return history.getRecent(Math.min(limit,settings.getHistoryLimit()));}
    public void clearHistory(){history.clear();}
    public BlockStateComparison compare(BlockStateSnapshot left,BlockStateSnapshot right){return new BlockStateComparison(left,right);}
    public BlockStateSettings getSettings(){return settings;}
}
