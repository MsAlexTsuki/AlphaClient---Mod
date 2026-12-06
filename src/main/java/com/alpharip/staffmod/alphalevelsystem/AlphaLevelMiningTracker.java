// --- Made By MsAlexTsuki ---
package com.alpharip.staffmod.alphalevelsystem;

import net.minecraft.client.Minecraft;
import net.minecraft.util.BlockPos;
import net.minecraft.util.MovingObjectPosition;
import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.gameevent.TickEvent;

/**
 * Client-side mining counter for Alpha Level.
 * This observes the local attack target and its block-state transition to air.
 * The reported count is client telemetry, not server-authoritative proof of mining.
 */
public final class AlphaLevelMiningTracker {
    private static volatile int pendingBlocks;
    private BlockPos lastTarget;
    private Block lastTargetBlock;
    private boolean lastTickAttacking;
    private int lastWorldIdentity;

    @SubscribeEvent
    public void onClientTick(TickEvent.ClientTickEvent event) {
        if (event.phase != TickEvent.Phase.END) return;
        Minecraft mc = Minecraft.getMinecraft();
        if (mc == null || mc.thePlayer == null || mc.theWorld == null
                || mc.currentScreen != null || mc.objectMouseOver == null
                || mc.objectMouseOver.typeOfHit != MovingObjectPosition.MovingObjectType.BLOCK) {
            resetTarget();
            return;
        }

        int worldIdentity = System.identityHashCode(mc.theWorld);
        if (lastWorldIdentity != worldIdentity) {
            resetTarget();
            lastWorldIdentity = worldIdentity;
        }

        BlockPos target = mc.objectMouseOver.getBlockPos();
        IBlockState state = mc.theWorld.getBlockState(target);
        Block block = state.getBlock();
        boolean attacking = mc.gameSettings.keyBindAttack.isKeyDown();

        if (lastTarget != null && lastTickAttacking && lastTarget.equals(target)
                && mc.theWorld.isAirBlock(lastTarget)) {
            addBrokenBlock();
        }

        lastTarget = target;
        lastTargetBlock = block;
        lastTickAttacking = attacking && block != null
                && block.getMaterial() != net.minecraft.block.material.Material.air;
    }

    private static synchronized void addBrokenBlock() {
        if (pendingBlocks < 10000) pendingBlocks++;
    }

    /** Returns and clears the local pending count for the authenticated XP heartbeat. */
    public static synchronized int consumePendingBlocks() {
        int count = pendingBlocks;
        pendingBlocks = 0;
        return count;
    }

    private void resetTarget() {
        lastTarget = null;
        lastTargetBlock = null;
        lastTickAttacking = false;
    }
}
