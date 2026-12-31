package com.alpharip.staffmod.prototypes.blockstateviewer;

import java.util.Objects;

/** Immutable property/value pair exposed by a block state. */
public final class BlockStateProperty {
    private final String name;
    private final String value;
    public BlockStateProperty(String name,String value) {
        if(name==null||name.trim().isEmpty())throw new IllegalArgumentException("name is required");
        this.name=name.trim();this.value=value==null?"":value.trim();
    }
    public String getName(){return name;} public String getValue(){return value;}
    @Override public boolean equals(Object o){if(!(o instanceof BlockStateProperty))return false;BlockStateProperty p=(BlockStateProperty)o;return name.equals(p.name)&&value.equals(p.value);}
    @Override public int hashCode(){return Objects.hash(name,value);}
    @Override public String toString(){return name+"="+value;}
}
