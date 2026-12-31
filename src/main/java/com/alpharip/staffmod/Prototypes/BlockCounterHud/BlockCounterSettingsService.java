package com.alpharip.staffmod.prototypes.blockcounterhud;

/** Validates and stores the current immutable HUD settings. */
public final class BlockCounterSettingsService {
    private final BlockCounterSettingsStore store;
    private final BlockCounterSettingsValidator validator = new BlockCounterSettingsValidator();

    public BlockCounterSettingsService(BlockCounterSettingsStore store) {
        if (store == null) {
            throw new IllegalArgumentException("store");
        }
        this.store = store;
    }

    public BlockCounterValidation update(BlockCounterSettings settings) {
        BlockCounterValidation validation = validator.validate(settings);
        if (validation.isValid()) {
            store.save(settings);
        }
        return validation;
    }

    public BlockCounterSettings current() {
        return store.load();
    }
}
