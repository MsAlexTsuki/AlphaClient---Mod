package com.alpharip.staffmod.chatemojishortcodes;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
/** Synchronized insertion-ordered catalogue with normalized keys. */
public final class InMemoryEmojiShortcodeRepository implements EmojiShortcodeRepository {
    private final Map<String,EmojiShortcode> definitions=new LinkedHashMap<String,EmojiShortcode>();
    public synchronized void put(EmojiShortcode value) {
        if(value==null) throw new IllegalArgumentException("shortcode cannot be null");
        definitions.put(value.getKey(),value);
    }
    public synchronized EmojiShortcode get(String key) {
        String normalized=EmojiShortcode.normalizeKey(key);
        return normalized==null?null:definitions.get(normalized);
    }
    public synchronized boolean remove(String key) {
        String normalized=EmojiShortcode.normalizeKey(key);
        return normalized!=null&&definitions.remove(normalized)!=null;
    }
    public synchronized void clear(){definitions.clear();}
    public synchronized List<EmojiShortcode> snapshot(){
        return Collections.unmodifiableList(new ArrayList<EmojiShortcode>(definitions.values()));
    }
}