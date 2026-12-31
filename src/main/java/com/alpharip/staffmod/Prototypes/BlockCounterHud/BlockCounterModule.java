package com.alpharip.staffmod.prototypes.blockcounterhud;

/** Composition root for settings, inventory service, event handler and local snapshots. */
public final class BlockCounterModule {
    private final BlockCounterSettingsStore settingsStore =
            new InMemoryBlockCounterSettingsStore();
    private final BlockCounterSettingsService settings =
            new BlockCounterSettingsService(settingsStore);
    private final BlockCounterStore store = new InMemoryBlockCounterStore();
    private final BlockCounterService service = new BlockCounterService();
    private final BlockCounterEventHandler handler;

    public BlockCounterModule(BlockCounterEventAdapter adapter) {
        service.setSettings(settings.current());
        handler = new BlockCounterEventHandler(service, adapter);
    }

    public BlockCounterService getService() {
        return service;
    }

    public BlockCounterSettingsService getSettings() {
        return settings;
    }

    public BlockCounterEventHandler getHandler() {
        return handler;
    }

    public BlockCounterValidation updateSettings(BlockCounterSettings replacement) {
        BlockCounterValidation validation = settings.update(replacement);
        if (validation.isValid()) {
            service.setSettings(replacement);
        }
        return validation;
    }

    public void save() {
        store.save(service.snapshot());
    }

    public void load() {
        BlockCounterSnapshot snapshot = store.load();
        if (snapshot == null) {
            return;
        }
        if (service.restore(snapshot)) {
            settings.update(snapshot.getSettings());
        }
    }

    public BlockCounterStore getStore() {
        return store;
    }
}
