package com.alpharip.staffmod.chatemojishortcodes;
/** Immutable location metadata for one replacement in the original input. */
public final class EmojiShortcodeMatch {
    private final EmojiShortcode shortcode;
    private final int startIndex,endIndex;
    public EmojiShortcodeMatch(EmojiShortcode shortcode,int startIndex,int endIndex){
        if(shortcode==null||startIndex<0||endIndex<=startIndex)throw new IllegalArgumentException("Invalid shortcode match");
        this.shortcode=shortcode;this.startIndex=startIndex;this.endIndex=endIndex;
    }
    public EmojiShortcode getShortcode(){return shortcode;}
    public int getStartIndex(){return startIndex;}
    public int getEndIndex(){return endIndex;}
}