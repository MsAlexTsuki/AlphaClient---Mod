package com.alpharip.staffmod.prototypes.blockcounterhud;
public final class BlockCounterSettingsService {
    private final BlockCounterSettingsStore store;
    private final BlockCounterSettingsValidator validator=new BlockCounterSettingsValidator();
    public BlockCounterSettingsService(BlockCounterSettingsStore s) {
        if(s==null)throw new IllegalArgumentException("store");
        store=s;
    }
    public BlockCounterValidation update(BlockCounterSettings s) {
        BlockCounterValidation v=validator.validate(s);
        if(v.isValid())store.save(s);
        return v;
    }
    public BlockCounterSettings current() {
        return store.load();
    }
}
