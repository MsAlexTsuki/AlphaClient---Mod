package com.alpharip.staffmod.blockguide;

import net.minecraft.item.ItemStack;

/** Immutable display entry for one possible block drop. */
public final class BlockGuideDrop {
    private final ItemStack stack;
    public BlockGuideDrop(ItemStack stack) {
        if (stack == null) throw new IllegalArgumentException("stack");
        this.stack = stack.copy();
    }
    public ItemStack getStack() { return stack.copy(); }
}
