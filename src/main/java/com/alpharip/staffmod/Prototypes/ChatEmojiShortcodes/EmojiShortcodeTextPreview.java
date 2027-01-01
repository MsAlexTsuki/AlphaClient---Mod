package com.alpharip.staffmod.chatemojishortcodes;
/** Read-only before/after preview for a parse result. */
public final class EmojiShortcodeTextPreview {
    private final String original,converted;
    private final int replacements;
    public EmojiShortcodeTextPreview(EmojiShortcodeParseResult result){
        if(result==null)throw new IllegalArgumentException("result cannot be null");
        original=result.getOriginalText();converted=result.getOutputText();replacements=result.getReplacementCount();
    }
    public String getOriginal(){return original;}
    public String getConverted(){return converted;}
    public int getReplacementCount(){return replacements;}
    public boolean isChanged(){return !original.equals(converted);}
}