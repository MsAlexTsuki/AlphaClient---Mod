package com.alpharip.staffmod.chatemojishortcodes;
import java.util.Locale;
/** Immutable shortcode definition, for example ":heart:" mapped to a glyph. */
public final class EmojiShortcode {
    private final String key, value, description;
    private final EmojiShortcodeCategory category;
    public EmojiShortcode(String key, String value) { this(key, value, "", EmojiShortcodeCategory.CUSTOM); }
    public EmojiShortcode(String key, String value, String description, EmojiShortcodeCategory category) {
        String normalized = normalizeKey(key);
        if (normalized == null) throw new IllegalArgumentException("Shortcode key is invalid");
        if (value == null || value.trim().isEmpty()) throw new IllegalArgumentException("Replacement value cannot be blank");
        this.key = normalized; this.value = value;
        this.description = description == null ? "" : description.trim();
        this.category = category == null ? EmojiShortcodeCategory.CUSTOM : category;
    }
    public String getKey() { return key; }
    public String getToken() { return ":" + key + ":"; }
    public String getValue() { return value; }
    public String getDescription() { return description; }
    public EmojiShortcodeCategory getCategory() { return category; }
    public static String normalizeKey(String key) {
        if (key == null) return null;
        String value = key.trim();
        if (value.startsWith(":") && value.endsWith(":") && value.length() > 2) value = value.substring(1, value.length()-1);
        value = value.toLowerCase(Locale.ROOT);
        if (value.isEmpty()) return null;
        for (int i=0;i<value.length();i++) {
            char c=value.charAt(i);
            if (!((c>='a'&&c<='z')||(c>='0'&&c<='9')||c=='_'||c=='-'||c=='+')) return null;
        }
        return value;
    }
}