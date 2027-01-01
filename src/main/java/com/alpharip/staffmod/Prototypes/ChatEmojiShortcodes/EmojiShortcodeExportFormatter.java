package com.alpharip.staffmod.chatemojishortcodes;
import java.util.List;
/** Formats definitions as stable key=value lines without writing files. */
public final class EmojiShortcodeExportFormatter {
    public String format(List<EmojiShortcode> definitions){
        if(definitions==null||definitions.isEmpty())return "";
        StringBuilder output=new StringBuilder();
        for(EmojiShortcode definition:definitions)if(definition!=null)output.append(definition.getKey()).append('=').append(definition.getValue()).append('\n');
        return output.toString();
    }
}