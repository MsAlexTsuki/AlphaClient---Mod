package com.alpharip.staffmod.chatwordfilter;
import java.util.Locale; import java.util.regex.Matcher; import java.util.regex.Pattern;
public final class WordFilterMatcher {
    public WordFilterMatch find(String text,WordFilterRule rule){
        if(text==null||rule==null)return null;
        String source=rule.isCaseSensitive()?text:text.toLowerCase(Locale.ROOT);
        String term=rule.isCaseSensitive()?rule.getTerm():rule.getTerm().toLowerCase(Locale.ROOT);
        int start=-1,end=-1;
        switch(rule.getMode()){
            case EXACT: if(source.equals(term)){start=0;end=text.length();} break;
            case PREFIX: if(source.startsWith(term)){start=0;end=term.length();} break;
            case SUBSTRING: start=source.indexOf(term); if(start>=0)end=start+term.length(); break;
            case WHOLE_WORD:
                Matcher words=Pattern.compile("(?<![\\p{L}\\p{N}_])"+Pattern.quote(term)+"(?![\\p{L}\\p{N}_])").matcher(source);
                if(words.find()){start=words.start();end=words.end();} break;
            case REGEX:
                Matcher regex=Pattern.compile(rule.getTerm(),rule.isCaseSensitive()?0:Pattern.CASE_INSENSITIVE|Pattern.UNICODE_CASE).matcher(text);
                if(regex.find()){start=regex.start();end=regex.end();} break;
            default: break;
        }
        return start<0?null:new WordFilterMatch(rule,start,end);
    }
}