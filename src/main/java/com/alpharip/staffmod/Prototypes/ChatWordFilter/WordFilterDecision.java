package com.alpharip.staffmod.chatwordfilter;
import java.util.ArrayList; import java.util.Collections; import java.util.List;
public final class WordFilterDecision {
    private final WordFilterResultCode code; private final String original,output,message;
    private final List<WordFilterMatch> matches; private final boolean displayable;
    public WordFilterDecision(WordFilterResultCode code,String original,String output,String message,List<WordFilterMatch> matches,boolean displayable){
        this.code=code;this.original=original;this.output=output;this.message=message;this.matches=Collections.unmodifiableList(new ArrayList<WordFilterMatch>(matches));this.displayable=displayable;
    }
    public WordFilterResultCode getCode(){return code;} public String getOriginal(){return original;} public String getOutput(){return output;}
    public String getMessage(){return message;} public List<WordFilterMatch> getMatches(){return matches;} public boolean isDisplayable(){return displayable;}
}