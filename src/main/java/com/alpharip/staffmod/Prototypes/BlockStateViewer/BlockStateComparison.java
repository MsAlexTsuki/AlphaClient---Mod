package com.alpharip.staffmod.prototypes.blockstateviewer;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.TreeMap;
import java.util.TreeSet;

/** Property-level comparison of two captured states. */
public final class BlockStateComparison {
    private final BlockStateSnapshot left,right;
    private final List<String> differences;
    public BlockStateComparison(BlockStateSnapshot left,BlockStateSnapshot right){
        if(left==null||right==null)throw new IllegalArgumentException("Both states are required");
        this.left=left;this.right=right;List<String> changes=new ArrayList<String>();
        if(!left.getRegistryId().equals(right.getRegistryId()))changes.add("block: "+left.getRegistryId()+" -> "+right.getRegistryId());
        if(left.getMetadata()!=right.getMetadata())changes.add("metadata: "+left.getMetadata()+" -> "+right.getMetadata());
        Map<String,String>a=map(left),b=map(right);Set<String>keys=new TreeSet<String>(String.CASE_INSENSITIVE_ORDER);keys.addAll(a.keySet());keys.addAll(b.keySet());
        for(String key:keys)if(!Objects.equals(a.get(key),b.get(key)))changes.add(key+": "+a.get(key)+" -> "+b.get(key));
        differences=Collections.unmodifiableList(changes);
    }
    private static Map<String,String> map(BlockStateSnapshot s){Map<String,String>m=new TreeMap<String,String>(String.CASE_INSENSITIVE_ORDER);for(BlockStateProperty p:s.getProperties())m.put(p.getName(),p.getValue());return m;}
    public BlockStateSnapshot getLeft(){return left;} public BlockStateSnapshot getRight(){return right;}
    public List<String> getDifferences(){return differences;} public boolean isEqual(){return differences.isEmpty();}
}
