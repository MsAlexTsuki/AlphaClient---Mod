package com.alpharip.staffmod.chatemojishortcodes;
import java.util.List;
/** Storage boundary for shortcode definitions. */
public interface EmojiShortcodeRepository {
    void put(EmojiShortcode shortcode);
    EmojiShortcode get(String key);
    boolean remove(String key);
    void clear();
    List<EmojiShortcode> snapshot();
}