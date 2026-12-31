package com.alpharip.staffmod.prototypes.datedisplayhud;

import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

/** Validates bounds and custom date patterns before settings are accepted. */
public final class DateDisplayValidator {
    private DateDisplayValidator(){}
    public static void validate(DateDisplayConfig c){
        if(c==null)throw new IllegalArgumentException("config is required");
        if(c.getFormat()==null||c.getStyle()==null||c.getPosition()==null||c.getColor()==null)
            throw new IllegalArgumentException("format, style, position, and color are required");
        if(Float.isNaN(c.getScale())||Float.isInfinite(c.getScale())||c.getScale()<0.5F||c.getScale()>2.0F)
            throw new IllegalArgumentException("scale must be between 0.5 and 2.0");
        if(c.getXOffset()<0||c.getXOffset()>1000||c.getYOffset()<0||c.getYOffset()>1000)
            throw new IllegalArgumentException("HUD offsets must be between 0 and 1000");
        if(c.getCustomPattern()==null||c.getCustomPattern().trim().isEmpty()||c.getCustomPattern().length()>64)
            throw new IllegalArgumentException("custom pattern must contain 1 to 64 characters");
        if(c.getFormat()==DateDisplayFormat.CUSTOM){
            try{DateTimeFormatter.ofPattern(c.getCustomPattern());}
            catch(IllegalArgumentException ex){throw new IllegalArgumentException("invalid custom date pattern",ex);}
        }
    }
}
