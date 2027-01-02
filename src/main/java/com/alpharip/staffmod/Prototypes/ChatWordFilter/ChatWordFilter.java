package com.alpharip.staffmod.staffops.ideas;

import com.alpharip.staffmod.chatwordfilter.*;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

/** Compatibility facade for the original caller-driven Chat Word Filter API. */
public final class ChatWordFilter {
    public static final String FEATURE_NAME = "Chat Word Filter";
    public static final String DESCRIPTION = "Applies case-insensitive configured word filtering to a supplied chat string.";
    private boolean enabled = true;
    private final Map<String,String> options = new LinkedHashMap<String,String>();
    private final List<String> records = new ArrayList<String>();
    private final Set<String> words = new LinkedHashSet<String>();
    private final WordFilterService service;
    private final WordFilterController controller;

    public ChatWordFilter() {
        WordFilterSettings defaults = WordFilterSettings.defaults();
        service = new WordFilterService(defaults,new InMemoryWordFilterRepository(),new InMemoryWordFilterRecordRepository());
        controller = new WordFilterController(service);
    }
    public synchronized boolean isEnabled(){return enabled;}
    public synchronized void setEnabled(boolean value){enabled=value;service.setEnabled(value);}
    public synchronized void setOption(String key,String value){if(key==null||key.trim().isEmpty())return;if(value==null)options.remove(key);else options.put(key,value);}
    public synchronized String getOption(String key,String fallback){String value=options.get(key);return value==null?fallback:value;}
    public synchronized Map<String,String> getOptions(){return Collections.unmodifiableMap(new LinkedHashMap<String,String>(options));}
    public synchronized void record(String value){if(value!=null)records.add(value);}
    public synchronized List<String> getRecords(){return Collections.unmodifiableList(new ArrayList<String>(records));}
    public synchronized List<String> searchRecords(String query){List<String> out=new ArrayList<String>();if(query==null||query.trim().isEmpty())return getRecords();String q=query.toLowerCase(Locale.ROOT);for(String v:records)if(v.toLowerCase(Locale.ROOT).contains(q))out.add(v);return Collections.unmodifiableList(out);}
    public synchronized void clearRecords(){records.clear();controller.clearRecords();}
    public synchronized void addWord(String word){
        if(word==null||word.trim().isEmpty())return;
        String normalized=word.trim().toLowerCase(Locale.ROOT);
        if(words.add(normalized)){
            controller.addRule(new WordFilterRule("legacy-"+words.size(),normalized,WordFilterCategory.GENERAL,WordFilterMatchMode.SUBSTRING,WordFilterAction.FLAG,"",words.size(),true,false));
        }
    }
    public synchronized boolean containsBlockedWord(String text){if(text==null)return false;String s=text.toLowerCase(Locale.ROOT);for(String w:words)if(s.contains(w))return true;return false;}
    public synchronized String filter(String text,String replacement){
        if(text==null)return "";
        String result=text;
        for(String word:words)result=result.replaceAll("(?i)"+java.util.regex.Pattern.quote(word),java.util.regex.Matcher.quoteReplacement(replacement==null?"***":replacement));
        return result;
    }
    public WordFilterController getController(){return controller;}
    public WordFilterService getService(){return service;}
}