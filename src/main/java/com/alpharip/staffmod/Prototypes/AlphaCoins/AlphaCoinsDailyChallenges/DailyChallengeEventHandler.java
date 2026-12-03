package com.alpharip.staffmod.AlphaCoins.AlphaCoinsDailyChallenges;

import net.minecraft.client.Minecraft;
import net.minecraft.entity.Entity;
import net.minecraft.entity.monster.EntityZombie;
import net.minecraft.entity.monster.IMob;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.event.entity.living.LivingDeathEvent;
import net.minecraftforge.event.world.BlockEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.gameevent.PlayerEvent;
import net.minecraftforge.fml.common.gameevent.TickEvent;

/** Collects supported client-session activity. The handler is registered on both Forge event buses. */
final class DailyChallengeEventHandler {
    private static final int TICKS_PER_MINUTE = 1200;
    private final AlphaDailyChallenges module;
    private int playtimeTicks;

    DailyChallengeEventHandler(AlphaDailyChallenges module) {
        this.module = module;
    }

    @SubscribeEvent
    public void onClientTick(TickEvent.ClientTickEvent event) {
        if (event.phase != TickEvent.Phase.END) return;
        Minecraft mc = Minecraft.getMinecraft();
        if (mc == null || mc.thePlayer == null || mc.theWorld == null) {
            playtimeTicks = 0;
            return;
        }
        if (mc.currentScreen != null && mc.currentScreen.doesGuiPauseGame()) return;

        module.getManager().activateProfile(mc.thePlayer.getUniqueID().toString());
        playtimeTicks++;
        if (playtimeTicks >= TICKS_PER_MINUTE) {
            playtimeTicks = 0;
            module.getManager().record(ChallengeMetric.PLAY_MINUTES, 1);
        }
    }

    @SubscribeEvent
    public void onBlockBreak(BlockEvent.BreakEvent event) {
        EntityPlayer player = event.getPlayer();
        if (isActivePlayer(player)) {
            module.getManager().record(ChallengeMetric.BLOCKS_BROKEN, 1);
        }
    }

    @SubscribeEvent
    public void onItemCrafted(PlayerEvent.ItemCraftedEvent event) {
        if (isActivePlayer(event.player) && event.crafting != null && event.crafting.stackSize > 0) {
            module.getManager().record(ChallengeMetric.ITEMS_CRAFTED, event.crafting.stackSize);
        }
    }

    @SubscribeEvent
    public void onLivingDeath(LivingDeathEvent event) {
        Entity killer = event.source == null ? null : event.source.getEntity();
        if (!(killer instanceof EntityPlayer) || !isActivePlayer((EntityPlayer) killer)) return;

        if (event.entityLiving instanceof IMob) {
            module.getManager().record(ChallengeMetric.HOSTILE_MOBS_KILLED, 1);
        }
        if (event.entityLiving instanceof EntityZombie) {
            module.getManager().record(ChallengeMetric.ZOMBIES_KILLED, 1);
        }
    }

    private boolean isActivePlayer(EntityPlayer player) {
        if (player == null) return false;
        String activeId = module.getManager().getActiveProfileId();
        return activeId != null && activeId.equals(player.getUniqueID().toString());
    }
}
