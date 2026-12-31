package com.alpharip.staffmod.prototypes.blockitemuse;
public final class UseItemStatePolicy {
    public boolean usable(UseItem i) {
        return i!=null&&i.getAmount()>0&&i.getDurability()>=0;
    }
    public boolean damageMatches(UseItem i, Boolean d) {
        return i!=null&&(d==null||d.booleanValue()==i.isDamaged());
    }
}
