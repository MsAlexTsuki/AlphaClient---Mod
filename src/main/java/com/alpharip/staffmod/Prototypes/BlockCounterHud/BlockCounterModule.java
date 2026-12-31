package com.alpharip.staffmod.prototypes.blockcounterhud;
public final class BlockCounterModule {
    private final BlockCounterSettingsStore settingsStore=new InMemoryBlockCounterSettingsStore();
    private final BlockCounterSettingsService settings=new BlockCounterSettingsService(settingsStore);
    private final BlockCounterStore store=new InMemoryBlockCounterStore();
    private final BlockCounterService service=new BlockCounterService();
    private final BlockCounterEventHandler handler;
    public BlockCounterModule(BlockCounterEventAdapter adapter) {
        service.setSettings(settings.current());
        handler=new BlockCounterEventHandler(service, adapter);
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
    public void save() {
        store.save(service.snapshot());
    }
    public void load() {
        service.restore(store.load());
    }
    public BlockCounterStore getStore() {
        return store;
    }
}
