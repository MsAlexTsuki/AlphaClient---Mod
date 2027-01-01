package com.alpharip.staffmod.buttonhoversounds;

import java.util.EnumMap;

/** Coordinates pointer transitions, mapping lookup, cooldowns and playback. */
public final class ButtonHoverSoundService {
    private final ButtonHoverAudioBackend backend;
    private final ButtonHoverSettingsRepository repository;
    private final ButtonHoverMappingValidator validator = new ButtonHoverMappingValidator();
    private final ButtonHoverCooldownTracker cooldowns = new ButtonHoverCooldownTracker();

    private final EnumMap<ButtonHoverCategory, ButtonHoverMapping> mappings =
            new EnumMap<ButtonHoverCategory, ButtonHoverMapping>(ButtonHoverCategory.class);

    private ButtonHoverSettings settings;
    private ButtonHoverTarget activeTarget;
    private String activeScreen;

    public ButtonHoverSoundService(ButtonHoverAudioBackend backend,
                                   ButtonHoverSettingsRepository repository) {
        if (backend == null || repository == null) {
            throw new IllegalArgumentException("Backend and repository are required.");
        }
        this.backend = backend;
        this.repository = repository;
        this.settings = repository.loadSettings();
        if (this.settings == null) {
            this.settings = ButtonHoverSettings.defaults();
        }
        this.mappings.putAll(repository.loadMappings());
    }

    /**
     * Supplies the control currently under the pointer. The sound is considered
     * only when the target changes, not on every frame spent over the same control.
     */
    public synchronized ButtonHoverSoundResult pointerMoved(
            String screenId, ButtonHoverTarget target, long timestamp) {
        if (screenId == null || screenId.trim().isEmpty() || timestamp < 0L) {
            return result(ButtonHoverSoundResultCode.INVALID_EVENT,
                    "Screen ID and valid timestamp are required.");
        }

        String screen = screenId.trim();
        if (!screen.equals(activeScreen)) {
            activeScreen = screen;
            activeTarget = null;
            cooldowns.clear();
        }

        if (target == null) {
            activeTarget = null;
            return result(ButtonHoverSoundResultCode.NO_TARGET,
                    "Pointer is outside an interactive control.");
        }
        if (!screen.equals(target.getScreenId())) {
            return result(ButtonHoverSoundResultCode.INVALID_EVENT,
                    "Target belongs to a different screen.");
        }
        if (target.equals(activeTarget)) {
            return result(ButtonHoverSoundResultCode.NO_TARGET,
                    "Pointer remains on the same control.");
        }

        activeTarget = target;
        return playFor(target, timestamp);
    }

    /** Processes the explicit transition model used by GUI adapters. */
    public synchronized ButtonHoverSoundResult handleEvent(ButtonHoverEvent event) {
        if (event == null) {
            return result(ButtonHoverSoundResultCode.INVALID_EVENT, "Event is required.");
        }
        if (event.getType() == ButtonHoverEvent.Type.ENTER) {
            ButtonHoverTarget target = event.getTarget();
            return pointerMoved(target.getScreenId(), target, event.getTimestamp());
        }
        if (event.getType() == ButtonHoverEvent.Type.EXIT) {
            String screen = activeScreen;
            if (screen == null && event.getTarget() != null) {
                screen = event.getTarget().getScreenId();
            }
            return screen == null
                    ? result(ButtonHoverSoundResultCode.NO_TARGET, "No active screen.")
                    : pointerMoved(screen, null, event.getTimestamp());
        }

        activeScreen = null;
        activeTarget = null;
        cooldowns.clear();
        return result(ButtonHoverSoundResultCode.NO_TARGET, "Screen transition cleared hover state.");
    }

    public synchronized ButtonHoverSoundResult screenClosed(String screenId) {
        if (screenId != null && screenId.equals(activeScreen)) {
            activeScreen = null;
            activeTarget = null;
            cooldowns.clear();
        }
        return result(ButtonHoverSoundResultCode.NO_TARGET, "Screen hover state cleared.");
    }

    public synchronized ButtonHoverSoundResult preview(ButtonHoverCategory category) {
        if (!settings.isEnabled()) {
            return result(ButtonHoverSoundResultCode.DISABLED, "Hover sounds are disabled.");
        }
        ButtonHoverMapping mapping = mappings.get(category);
        if (mapping == null) {
            return result(ButtonHoverSoundResultCode.NO_MAPPING, "No mapping for category.");
        }
        return play(mapping, true);
    }

    public synchronized void updateSettings(ButtonHoverSettings value) {
        if (value == null) {
            throw new IllegalArgumentException("Settings are required.");
        }
        settings = value;
        repository.saveSettings(value);
    }

    public synchronized void saveMapping(ButtonHoverMapping mapping) {
        if (!validator.isValid(mapping)) {
            throw new IllegalArgumentException("Invalid hover sound mapping.");
        }
        mappings.put(mapping.getCategory(), mapping);
        repository.saveMapping(mapping);
    }

    public synchronized boolean removeMapping(ButtonHoverCategory category) {
        if (category == null) {
            throw new IllegalArgumentException("Category is required.");
        }
        boolean removed = mappings.remove(category) != null;
        if (removed) {
            repository.removeMapping(category);
        }
        return removed;
    }

    public synchronized ButtonHoverSoundSnapshot snapshot() {
        return new ButtonHoverSoundSnapshot(settings, mappings, activeTarget);
    }

    private ButtonHoverSoundResult playFor(ButtonHoverTarget target, long timestamp) {
        if (!settings.isEnabled()) {
            return result(ButtonHoverSoundResultCode.DISABLED, "Hover sounds are disabled.");
        }

        ButtonHoverMapping mapping = mappings.get(target.getCategory());
        if (mapping == null) {
            return result(ButtonHoverSoundResultCode.NO_MAPPING,
                    "No sound mapping for " + target.getCategory() + ".");
        }
        if (!cooldowns.allow(target.getIdentity(), timestamp, settings.getCooldownMillis())) {
            return result(ButtonHoverSoundResultCode.COOLDOWN, "Hover cooldown is active.");
        }
        return play(mapping, false);
    }

    private ButtonHoverSoundResult play(ButtonHoverMapping mapping, boolean preview) {
        float effectiveVolume = settings.getVolume() * mapping.getVolumeMultiplier();
        boolean accepted = backend.play(mapping.getSoundId(), effectiveVolume, mapping.getPitch());
        if (!accepted) {
            return result(ButtonHoverSoundResultCode.BACKEND_REJECTED,
                    "Audio backend rejected playback.");
        }
        return result(preview ? ButtonHoverSoundResultCode.PREVIEW_PLAYED
                        : ButtonHoverSoundResultCode.PLAYED,
                preview ? "Preview playback requested." : "Hover playback requested.");
    }

    private static ButtonHoverSoundResult result(ButtonHoverSoundResultCode code, String message) {
        return new ButtonHoverSoundResult(code, message);
    }
}
