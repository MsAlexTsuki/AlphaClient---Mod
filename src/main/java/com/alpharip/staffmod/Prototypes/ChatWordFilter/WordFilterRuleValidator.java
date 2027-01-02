package com.alpharip.staffmod.chatwordfilter;
import java.util.regex.Pattern;
import java.util.regex.PatternSyntaxException;
public final class WordFilterRuleValidator {
    public String validate(WordFilterRule r) {
        if(r==null)return "Rule is required.";
        if(blank(r.getId())||r.getId().length()>128)return "Rule ID must contain 1-128 characters.";
        if(blank(r.getTerm())||r.getTerm().length()>256)return "Term must contain 1-256 characters.";
        if(r.getCategory()==null||r.getMode()==null||r.getAction()==null)return "Category, match mode and action are required.";
        if(r.getAction()==WordFilterAction.REPLACE && r.getReplacement()==null)return "Replacement text is required.";
        if(r.getMode()==WordFilterMatchMode.REGEX)try{Pattern.compile(r.getTerm(),r.isCaseSensitive()?0:Pattern.CASE_INSENSITIVE|Pattern.UNICODE_CASE);}catch(PatternSyntaxException e){return "Invalid regular expression: "+e.getDescription();}
        return null;
    }
    private boolean blank(String s){return s==null||s.trim().isEmpty();}
}