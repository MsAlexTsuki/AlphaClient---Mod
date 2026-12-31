package com.alpharip.staffmod.prototypes.blockitemdrop;

/** Reusable positive-stack and inclusive amount-range checks. */
public final class DropAmountPolicy {
    public boolean isValid(DropItem item) {
        return item != null && item.getAmount() > 0;
    }

    public boolean within(DropItem item, int minimum, int maximum) {
        return isValid(item)
                && minimum > 0
                && maximum >= minimum
                && item.getAmount() >= minimum
                && item.getAmount() <= maximum;
    }
}
