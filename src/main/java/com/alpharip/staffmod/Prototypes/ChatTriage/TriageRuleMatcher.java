package com.alpharip.staffmod.chattriage;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
public final class TriageRuleMatcher {
    public TriageRuleMatch match(TriageRule rule,String text) {
        if(rule==null || text==null) return null;
        String source=rule.isCaseSensitive()?text:text.toLowerCase(Locale.ROOT);
        String pattern=rule.isCaseSensitive()?rule.getPattern():rule.getPattern().toLowerCase(Locale.ROOT);
        switch(rule.getMode()) {
            case EXACT: return source.equals(pattern)?new TriageRuleMatch(rule,0,text.length()):null;
            case PREFIX: return source.startsWith(pattern)?new TriageRuleMatch(rule,0,pattern.length()):null;
            case CONTAINS:
            int index=source.indexOf(pattern);
            return index<0?null:new TriageRuleMatch(rule,index,index+pattern.length());
            case REGEX:
            try {
                Matcher matcher=Pattern.compile(rule.getPattern(),rule.isCaseSensitive()?0:Pattern.CASE_INSENSITIVE).matcher(text);
                return matcher.find()?new TriageRuleMatch(rule,matcher.start(),matcher.end()):null;
            }
            catch(RuntimeException invalidPattern) {
                return null;
            }
            default: return null;
        }
    }
}
