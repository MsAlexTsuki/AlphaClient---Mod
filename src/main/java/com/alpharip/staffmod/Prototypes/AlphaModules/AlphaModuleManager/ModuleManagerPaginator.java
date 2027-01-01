package com.alpharip.staffmod.Prototypes.AlphaModuleManager;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
public final class ModuleManagerPaginator {
    public <T> List<T> page(List<T> items,int page,int pageSize){
        if(items==null||items.isEmpty())return Collections.emptyList();
        int size=Math.max(1,pageSize),start=Math.max(0,page)*size;
        if(start>=items.size())return Collections.emptyList();
        return Collections.unmodifiableList(new ArrayList<T>(items.subList(start,Math.min(items.size(),start+size))));
    }
    public int pageCount(int total,int pageSize){int size=Math.max(1,pageSize);return total<=0?0:(total+size-1)/size;}
}