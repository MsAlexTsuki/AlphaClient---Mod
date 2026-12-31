package com.alpharip.staffmod.staffops.ideas;

import com.alpharip.staffmod.Prototypes.BasicGamepadSupport.GamepadInputSource;
import com.alpharip.staffmod.Prototypes.BasicGamepadSupport.GamepadSettings;
import com.alpharip.staffmod.Prototypes.BasicGamepadSupport.GamepadMappingProfile;
import com.alpharip.staffmod.Prototypes.BasicGamepadSupport.GamepadSupportService;

/** Compatibility facade preserving the original configuration fields. */
public class BasicGamepadSupport {
    public boolean enabled = true;
    public String mode = "default";
    private GamepadSupportService service;
    public void configure(GamepadInputSource source, GamepadSettings settings, GamepadMappingProfile profile) {
        service = new GamepadSupportService(source, settings, profile);
    }
    public GamepadSupportService getService() { return service; }
}
