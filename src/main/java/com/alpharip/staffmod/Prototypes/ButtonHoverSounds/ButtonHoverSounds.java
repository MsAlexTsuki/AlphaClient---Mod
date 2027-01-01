package com.alpharip.staffmod.buttonhoversounds;

/**
 * Compatibility facade retaining the original public enabled and volume fields.
 * A real audio backend must be supplied to enable playback.
 */
public class ButtonHoverSounds {
    public boolean enabled = true;
    public float volume = 1.0F;

    private final ButtonHoverSoundService service;

    public ButtonHoverSounds() {
        this(new ButtonHoverAudioBackend() {
            @Override
            public boolean play(String soundId, float volume, float pitch) {
                return false;
            }
        }, new InMemoryButtonHoverSettingsRepository());
    }

    public ButtonHoverSounds(ButtonHoverAudioBackend backend,
                             ButtonHoverSettingsRepository repository) {
        service = new ButtonHoverSoundService(backend, repository);
        ButtonHoverSettings settings = service.snapshot().getSettings();
        enabled = settings.isEnabled();
        volume = settings.getVolume();
    }

    public ButtonHoverSoundService getService() {
        syncSettings();
        return service;
    }

    public void setEnabled(boolean value) {
        enabled = value;
        syncSettings();
    }

    public void setVolume(float value) {
        volume = value;
        syncSettings();
    }

    private void syncSettings() {
        service.updateSettings(new ButtonHoverSettings(
                enabled,
                volume,
                service.snapshot().getSettings().getCooldownMillis()));
    }
}
