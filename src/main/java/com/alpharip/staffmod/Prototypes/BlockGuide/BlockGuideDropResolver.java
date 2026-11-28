package com.alpharip.staffmod.blockguide;

import java.util.ArrayList;
import java.util.List;
import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import net.minecraft.item.ItemStack;
import net.minecraft.util.BlockPos;
import net.minecraft.world.World;

/** Resolves the block's vanilla/Forge drop list for the current state and zero fortune. */
public final class BlockGuideDropResolver {
    public List<BlockGuideDrop> resolve(Block block, World world, BlockPos pos, IBlockState state) {
        List<BlockGuideDrop> result = new ArrayList<BlockGuideDrop>();
        if (block == null || world == null || pos == null || state == null) return result;
        try {
            List<ItemStack> drops = block.getDrops(world, pos, state, 0);
            if (drops != null) {
                for (ItemStack stack : drops) {
                    if (stack != null) result.add(new BlockGuideDrop(stack));
                }
            }
        } catch (RuntimeException ignored) {
            // Some modded blocks require a live server-side context; keep the HUD usable.
        }
        return result;
    }
}
