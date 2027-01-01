package com.alpharip.staffmod.chatemojishortcodes;
/** UI-neutral operations for a future shortcode settings screen. */
public final class EmojiShortcodeController {
    private final EmojiShortcodeService service;
    public EmojiShortcodeController(EmojiShortcodeService service){if(service==null)throw new IllegalArgumentException("service cannot be null");this.service=service;}
    public EmojiShortcode add(String key,String value,String description,EmojiShortcodeCategory category){return service.add(key,value,description,category);}
    public boolean remove(String key){return service.remove(key);}
    public void clear(){service.clear();}
    public EmojiShortcodeParseResult preview(String text){return service.parse(text);}
    public EmojiShortcodeSnapshot snapshot(){return new EmojiShortcodeSnapshot(service);}
}