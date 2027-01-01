package com.alpharip.staffmod.chatemojishortcodes;
import java.util.ArrayList;
import java.util.List;
/** Imports caller-provided key=value lines; it does not access the file system. */
public final class EmojiShortcodeImportService {
    private final EmojiShortcodeService service;
    public EmojiShortcodeImportService(EmojiShortcodeService service){if(service==null)throw new IllegalArgumentException("service cannot be null");this.service=service;}
    /** Blank lines and lines beginning with # are ignored; invalid lines are reported independently. */
    public EmojiShortcodeImportResult importLines(List<String> lines){
        int imported=0;List<String> errors=new ArrayList<String>();
        if(lines==null){errors.add("Input lines cannot be null");return new EmojiShortcodeImportResult(0,errors);}
        for(int i=0;i<lines.size();i++){
            String line=lines.get(i);
            if(line==null||line.trim().isEmpty()||line.trim().startsWith("#"))continue;
            int separator=line.indexOf('=');
            if(separator<=0||separator==line.length()-1){errors.add("Line "+(i+1)+": expected key=value");continue;}
            try{service.add(line.substring(0,separator).trim(),line.substring(separator+1));imported++;}
            catch(IllegalArgumentException exception){errors.add("Line "+(i+1)+": "+exception.getMessage());}
        }
        return new EmojiShortcodeImportResult(imported,errors);
    }
}