package com.alpharip.staffmod.chatemojishortcodes;
/** Shared validation for definitions and bounded parser input. */
public final class EmojiShortcodeValidator {
    public boolean isValidDefinition(String key,String value){return EmojiShortcode.normalizeKey(key)!=null&&value!=null&&!value.trim().isEmpty();}
    public boolean isValidInput(String input,EmojiShortcodeSettings settings){return input!=null&&settings!=null&&input.length()<=settings.getMaximumInputLength();}
    public String validateDefinition(String key,String value){
        if(EmojiShortcode.normalizeKey(key)==null)return "Invalid shortcode key";
        if(value==null||value.trim().isEmpty())return "Replacement cannot be blank";
        return "";
    }
}