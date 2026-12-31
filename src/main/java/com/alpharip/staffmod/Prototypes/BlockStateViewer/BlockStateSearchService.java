package com.alpharip.staffmod.prototypes.blockstateviewer;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Searches supplied snapshots without accessing Minecraft runtime state. */
public final class BlockStateSearchService {
    public List<BlockStateSnapshot> search(List<BlockStateSnapshot> states,String query,BlockStateFilter filter){
        if(states==null)return Collections.emptyList();
        BlockStateQuery parsed=new BlockStateQuery(query);List<BlockStateSnapshot> matches=new ArrayList<BlockStateSnapshot>();
        for(BlockStateSnapshot state:states)if(state!=null&&parsed.matches(state)&&(filter==null||filter.matches(state)))matches.add(state);
        return Collections.unmodifiableList(matches);
    }
}
