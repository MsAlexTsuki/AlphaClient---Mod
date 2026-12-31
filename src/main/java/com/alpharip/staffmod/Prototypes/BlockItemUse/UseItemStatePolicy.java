package com.alpharip.staffmod.prototypes.blockitemuse;

/** Applies reusable item-state checks before item-use policy evaluation. */
public final class UseItemStatePolicy {
    public boolean usable(UseItem item) {
        return item != null && item.getAmount() > 0 && item.getDurability() >= 0;
    }

    public boolean damageMatches(UseItem item, Boolean expectedDamaged) {
        return item != null
                && (expectedDamaged == null
                || expectedDamaged.booleanValue() == item.isDamaged());
    }
}
