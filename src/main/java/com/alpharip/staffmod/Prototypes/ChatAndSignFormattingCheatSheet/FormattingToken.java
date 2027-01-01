package com.alpharip.staffmod.staffops.ideas;

/** One parsed piece of input: plain text or a recognized formatting code. */
public final class FormattingToken {
    public enum Type { TEXT, CODE }

    private final Type type;
    private final String text;
    private final FormattingCode code;

    private FormattingToken(Type type, String text, FormattingCode code) {
        this.type = type;
        this.text = text;
        this.code = code;
    }

    public static FormattingToken text(String value) {
        return new FormattingToken(Type.TEXT, value, null);
    }

    public static FormattingToken code(FormattingCode value) {
        if (value == null) throw new IllegalArgumentException("code cannot be null");
        return new FormattingToken(Type.CODE, "", value);
    }

    public Type getType() { return type; }
    public String getText() { return text; }
    public FormattingCode getCode() { return code; }
}
