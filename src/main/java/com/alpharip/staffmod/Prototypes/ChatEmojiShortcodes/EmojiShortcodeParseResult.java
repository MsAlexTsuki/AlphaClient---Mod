package com.alpharip.staffmod.chatemojishortcodes;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
/** Immutable parse output, status, diagnostics and replacement metadata. */
public final class EmojiShortcodeParseResult {
    private final EmojiShortcodeResultCode code;
    private final String originalText,outputText,message;
    private final List<EmojiShortcodeMatch> matches;
    public EmojiShortcodeParseResult(EmojiShortcodeResultCode code,String originalText,String outputText,List<EmojiShortcodeMatch> matches,String message){
        if(code==null)throw new IllegalArgumentException("code cannot be null");
        this.code=code;this.originalText=originalText==null?"":originalText;
        this.outputText=outputText==null?this.originalText:outputText;
        this.matches=Collections.unmodifiableList(new ArrayList<EmojiShortcodeMatch>(matches==null?Collections.<EmojiShortcodeMatch>emptyList():matches));
        this.message=message==null?"":message;
    }
    public EmojiShortcodeResultCode getCode(){return code;}
    public String getOriginalText(){return originalText;}
    public String getOutputText(){return outputText;}
    public List<EmojiShortcodeMatch> getMatches(){return matches;}
    public String getMessage(){return message;}
    public int getReplacementCount(){return matches.size();}
    public boolean hasReplacements(){return !matches.isEmpty();}
}