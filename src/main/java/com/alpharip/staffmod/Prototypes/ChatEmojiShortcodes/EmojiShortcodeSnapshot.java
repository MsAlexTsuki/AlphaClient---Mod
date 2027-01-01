package com.alpharip.staffmod.chatemojishortcodes;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
/** Immutable catalogue/settings view for a future GUI. */
public final class EmojiShortcodeSnapshot {
    private final boolean enabled;
    private final EmojiShortcodeSettings settings;
    private final List<EmojiShortcode> definitions;
    public EmojiShortcodeSnapshot(EmojiShortcodeService service){
        if(service==null)throw new IllegalArgumentException("service cannot be null");
        settings=service.getSettings();enabled=settings.isEnabled();
        definitions=Collections.unmodifiableList(new ArrayList<EmojiShortcode>(service.getDefinitions()));
    }
    public boolean isEnabled(){return enabled;}
    public EmojiShortcodeSettings getSettings(){return settings;}
    public List<EmojiShortcode> getDefinitions(){return definitions;}
    public int getDefinitionCount(){return definitions.size();}
}