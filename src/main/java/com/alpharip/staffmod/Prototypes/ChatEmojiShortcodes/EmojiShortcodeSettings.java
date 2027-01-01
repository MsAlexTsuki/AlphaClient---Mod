package com.alpharip.staffmod.chatemojishortcodes;
/** Immutable parsing preferences. */
public final class EmojiShortcodeSettings {
    private final boolean enabled,caseSensitive,preserveUnknown,requireBoundaries;
    private final int maximumInputLength;
    public EmojiShortcodeSettings(boolean enabled,boolean caseSensitive,boolean preserveUnknown,boolean requireBoundaries,int maximumInputLength){
        if(maximumInputLength<1)throw new IllegalArgumentException("maximumInputLength must be positive");
        this.enabled=enabled;this.caseSensitive=caseSensitive;this.preserveUnknown=preserveUnknown;this.requireBoundaries=requireBoundaries;this.maximumInputLength=maximumInputLength;
    }
    public static EmojiShortcodeSettings defaults(){return new EmojiShortcodeSettings(false,false,true,true,12000);}
    public boolean isEnabled(){return enabled;}
    public boolean isCaseSensitive(){return caseSensitive;}
    public boolean isPreserveUnknown(){return preserveUnknown;}
    public boolean isRequireBoundaries(){return requireBoundaries;}
    public int getMaximumInputLength(){return maximumInputLength;}
    public EmojiShortcodeSettings withEnabled(boolean value){return new EmojiShortcodeSettings(value,caseSensitive,preserveUnknown,requireBoundaries,maximumInputLength);}
}