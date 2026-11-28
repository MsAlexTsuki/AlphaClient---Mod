package com.alpharip.staffmod.blockguide;

import java.util.List;
import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.Minecraft;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.util.BlockPos;
import net.minecraft.util.ResourceLocation;
import net.minecraft.world.World;

/** Reads block metadata from the live 1.8.9 client world. */
public final class BlockGuideDataProvider {
    private final BlockGuideDropResolver dropResolver = new BlockGuideDropResolver();

    public BlockGuideSnapshot inspect(World world, EntityPlayer player, BlockPos pos) {
        if (world == null || player == null || pos == null) return null;
        IBlockState state = world.getBlockState(pos);
        if (state == null) return null;
        Block block = state.getBlock();
        if (block == null) return null;

        float hardness;
        try { hardness = block.getBlockHardness(world, pos); }
        catch (RuntimeException ex) { hardness = -1.0F; }

        String tool;
        try { tool = block.getHarvestTool(state); }
        catch (RuntimeException ex) { tool = ""; }
        int level;
        try { level = block.getHarvestLevel(state); }
        catch (RuntimeException ex) { level = -1; }

        boolean harvestable;
        try { harvestable = player.canHarvestBlock(block); }
        catch (RuntimeException ex) { harvestable = false; }

        ResourceLocation key = (ResourceLocation) Block.blockRegistry.getNameForObject(block);
        String id = key == null ? "unknown" : key.toString();
        String name;
        try { name = block.getLocalizedName(); }
        catch (RuntimeException ex) { name = block.getUnlocalizedName(); }

        List<BlockGuideDrop> drops = dropResolver.resolve(block, world, pos, state);
        return new BlockGuideSnapshot(name, id, hardness, tool, level, harvestable, pos, drops);
    }

    public BlockGuideSnapshot inspectCurrentTarget() {
        Minecraft mc = Minecraft.getMinecraft();
        if (mc.thePlayer == null || mc.theWorld == null || mc.objectMouseOver == null
                || mc.objectMouseOver.getBlockPos() == null) return null;
        return inspect(mc.theWorld, mc.thePlayer, mc.objectMouseOver.getBlockPos());
    }
}
