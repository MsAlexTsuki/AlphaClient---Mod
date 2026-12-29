package com.alpharip.staffmod.Prototypes.ArmorUpgradeComparison;
import java.util.Map;
public final class ArmorComparisonValidator {
    public String validate(ArmorLoadout loadout){
        if(loadout==null)return "Loadout is required.";
        if(loadout.getName()==null||loadout.getName().trim().isEmpty())return "Loadout name is required.";
        for(Map.Entry<ArmorSlot,ArmorPiece> e:loadout.getPieces().entrySet()){
            ArmorPiece p=e.getValue();
            if(p==null)return "Armor piece is missing for "+e.getKey()+".";
            if(p.getSlot()!=e.getKey())return "Armor slot does not match map key.";
            if(p.getItemId()==null||p.getItemId().trim().isEmpty())return "Item ID is required.";
            if(!finite(p.getProtection())||p.getProtection()<0)return "Protection must be a finite non-negative value.";
            if(p.getMaximumDurability()<0||p.getDurabilityRemaining()<0||p.getDurabilityRemaining()>p.getMaximumDurability())return "Durability values are outside valid bounds.";
        }
        return null;
    }
    public String validate(ArmorComparisonSettings s){
        if(s==null)return "Comparison settings are required.";
        double a=s.getProtectionWeight(),b=s.getDurabilityWeight();
        if(!finite(a)||!finite(b)||a<0||b<0||a+b<=0)return "Weights must be finite, non-negative, and not both zero.";
        return null;
    }
    private boolean finite(double v){return !Double.isNaN(v)&&!Double.isInfinite(v);}
}