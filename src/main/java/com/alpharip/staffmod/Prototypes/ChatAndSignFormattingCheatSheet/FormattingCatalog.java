package com.alpharip.staffmod.staffops.ideas;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** Builds and exposes the fixed legacy formatting reference catalog. */
public final class FormattingCatalog {
    private final Map<Character, FormattingEntry> entries;

    public FormattingCatalog() {
        Map<Character, FormattingEntry> values = new LinkedHashMap<Character, FormattingEntry>();
        add(values, FormattingCode.BLACK, "Black text color.", "Black text");
        add(values, FormattingCode.DARK_BLUE, "Dark blue text color.", "Dark blue text");
        add(values, FormattingCode.DARK_GREEN, "Dark green text color.", "Dark green text");
        add(values, FormattingCode.DARK_AQUA, "Dark aqua text color.", "Dark aqua text");
        add(values, FormattingCode.DARK_RED, "Dark red text color.", "Dark red text");
        add(values, FormattingCode.DARK_PURPLE, "Dark purple text color.", "Dark purple text");
        add(values, FormattingCode.GOLD, "Gold text color.", "Gold text");
        add(values, FormattingCode.GRAY, "Gray text color.", "Gray text");
        add(values, FormattingCode.DARK_GRAY, "Dark gray text color.", "Dark gray text");
        add(values, FormattingCode.BLUE, "Blue text color.", "Blue text");
        add(values, FormattingCode.GREEN, "Green text color.", "Green text");
        add(values, FormattingCode.AQUA, "Aqua text color.", "Aqua text");
        add(values, FormattingCode.RED, "Red text color.", "Red text");
        add(values, FormattingCode.LIGHT_PURPLE, "Light purple text color.", "Light purple text");
        add(values, FormattingCode.YELLOW, "Yellow text color.", "Yellow text");
        add(values, FormattingCode.WHITE, "White text color.", "White text");
        add(values, FormattingCode.OBFUSCATED, "Obfuscates rendered characters.", "Obfuscated text");
        add(values, FormattingCode.BOLD, "Renders text in bold.", "Bold text");
        add(values, FormattingCode.STRIKETHROUGH, "Adds a strikethrough decoration.", "Strikethrough text");
        add(values, FormattingCode.UNDERLINE, "Adds an underline decoration.", "Underlined text");
        add(values, FormattingCode.ITALIC, "Renders text in italics.", "Italic text");
        add(values, FormattingCode.RESET, "Clears active color and style formatting.", "Normal text");
        entries = Collections.unmodifiableMap(values);
    }

    private static void add(Map<Character, FormattingEntry> target, FormattingCode code,
                            String description, String example) {
        target.put(Character.valueOf(code.getCode()),
                new FormattingEntry(code, description, example));
    }

    public FormattingEntry find(char code) {
        return entries.get(Character.valueOf(Character.toLowerCase(code)));
    }

    public List<FormattingEntry> getEntries() {
        return Collections.unmodifiableList(new ArrayList<FormattingEntry>(entries.values()));
    }

    public int size() { return entries.size(); }
}
