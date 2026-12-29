package com.alpharip.staffmod.Prototypes.ArmorUpgradeComparison;
import java.util.Collections;
import java.util.EnumMap;
import java.util.Map;
public final class ArmorLoadout {
    private final String name;
    private final Map<ArmorSlot,ArmorPiece> pieces;
    public ArmorLoadout(String name, Map<ArmorSlot,ArmorPiece> pieces) {
        this.name=name;
        EnumMap<ArmorSlot,ArmorPiece> copy=new EnumMap<ArmorSlot,ArmorPiece>(ArmorSlot.class);
        if(pieces!=null) copy.putAll(pieces);
        this.pieces=Collections.unmodifiableMap(copy);
    }
    public String getName(){return name;}
    public ArmorPiece get(ArmorSlot slot){return pieces.get(slot);}
    public Map<ArmorSlot,ArmorPiece> getPieces(){return pieces;}
}