package com.alpharip.staffmod.chatemojishortcodes;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
/** Case-insensitive substring search across keys, replacement values and descriptions. */
public final class EmojiShortcodeCatalogSearch {
    public List<EmojiShortcode> search(List<EmojiShortcode> definitions,String query){
        if(definitions==null||query==null||query.trim().isEmpty())return Collections.emptyList();
        String needle=query.trim().toLowerCase(Locale.ROOT);
        List<EmojiShortcode> matches=new ArrayList<EmojiShortcode>();
        for(EmojiShortcode value:definitions){
            if(value==null)continue;
            if(value.getKey().toLowerCase(Locale.ROOT).contains(needle)
                    ||value.getValue().toLowerCase(Locale.ROOT).contains(needle)
                    ||value.getDescription().toLowerCase(Locale.ROOT).contains(needle))matches.add(value);
        }
        return Collections.unmodifiableList(matches);
    }
}