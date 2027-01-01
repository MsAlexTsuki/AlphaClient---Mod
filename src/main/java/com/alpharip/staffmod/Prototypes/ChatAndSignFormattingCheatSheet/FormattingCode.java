package com.alpharip.staffmod.staffops.ideas;

/** Minecraft legacy formatting codes available in the 1.8.x code set. */
public enum FormattingCode {
    BLACK('0', "Black", FormattingCategory.COLOR),
    DARK_BLUE('1', "Dark Blue", FormattingCategory.COLOR),
    DARK_GREEN('2', "Dark Green", FormattingCategory.COLOR),
    DARK_AQUA('3', "Dark Aqua", FormattingCategory.COLOR),
    DARK_RED('4', "Dark Red", FormattingCategory.COLOR),
    DARK_PURPLE('5', "Dark Purple", FormattingCategory.COLOR),
    GOLD('6', "Gold", FormattingCategory.COLOR),
    GRAY('7', "Gray", FormattingCategory.COLOR),
    DARK_GRAY('8', "Dark Gray", FormattingCategory.COLOR),
    BLUE('9', "Blue", FormattingCategory.COLOR),
    GREEN('a', "Green", FormattingCategory.COLOR),
    AQUA('b', "Aqua", FormattingCategory.COLOR),
    RED('c', "Red", FormattingCategory.COLOR),
    LIGHT_PURPLE('d', "Light Purple", FormattingCategory.COLOR),
    YELLOW('e', "Yellow", FormattingCategory.COLOR),
    WHITE('f', "White", FormattingCategory.COLOR),
    OBFUSCATED('k', "Obfuscated", FormattingCategory.TEXT_STYLE),
    BOLD('l', "Bold", FormattingCategory.TEXT_STYLE),
    STRIKETHROUGH('m', "Strikethrough", FormattingCategory.TEXT_STYLE),
    UNDERLINE('n', "Underline", FormattingCategory.TEXT_STYLE),
    ITALIC('o', "Italic", FormattingCategory.TEXT_STYLE),
    RESET('r', "Reset", FormattingCategory.RESET);

    private final char code;
    private final String displayName;
    private final FormattingCategory category;

    FormattingCode(char code, String displayName, FormattingCategory category) {
        this.code = code;
        this.displayName = displayName;
        this.category = category;
    }

    public char getCode() { return code; }
    public String getDisplayName() { return displayName; }
    public FormattingCategory getCategory() { return category; }
    public String getLegacySequence() { return "\u00a7" + code; }

    public static FormattingCode fromCode(char value) {
        char normalized = Character.toLowerCase(value);
        for (FormattingCode formattingCode : values()) {
            if (formattingCode.code == normalized) return formattingCode;
        }
        return null;
    }
}
