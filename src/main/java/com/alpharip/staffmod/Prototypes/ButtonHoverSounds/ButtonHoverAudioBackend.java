package com.alpharip.staffmod.buttonhoversounds;

/**
 * Playback boundary. A Minecraft 1.8.9 adapter can implement this interface
 * without coupling the hover state machine to a specific sound engine.
 */
public interface ButtonHoverAudioBackend {
    boolean play(String soundId, float volume, float pitch);
}
