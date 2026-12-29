package com.alpharip.staffmod.Prototypes.SeniorCoachingBoard;

import net.minecraft.client.settings.KeyBinding;
import net.minecraftforge.fml.client.registry.ClientRegistry;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.gameevent.InputEvent;
import org.lwjgl.input.Keyboard;

/** Optional key adapter. Registration is explicit and the default key is unbound. */
final class CoachingKeyHandler {
    private final SeniorCoachingBoardModule module;
    private final KeyBinding openKey = new KeyBinding(
            "Open Senior Coaching Board", Keyboard.KEY_NONE, "AlphaClient");

    CoachingKeyHandler(SeniorCoachingBoardModule module) { this.module = module; }

    void register() { ClientRegistry.registerKeyBinding(openKey); }

    @SubscribeEvent
    public void onKeyInput(InputEvent.KeyInputEvent event) {
        if (openKey.isPressed()) module.open();
    }
}
