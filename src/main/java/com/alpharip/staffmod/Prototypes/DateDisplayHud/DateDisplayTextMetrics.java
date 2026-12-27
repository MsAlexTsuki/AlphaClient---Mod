package com.alpharip.staffmod.prototypes.datedisplayhud;

import net.minecraft.client.gui.FontRenderer;

/** Font measurement kept separate from position calculation. */
public final class DateDisplayTextMetrics {
    private DateDisplayTextMetrics(){}
    public static int width(FontRenderer font,String text,float scale){
        if(font==null||text==null||scale<=0.0F)throw new IllegalArgumentException("font, text, and positive scale are required");
        return (int)Math.ceil(font.getStringWidth(text)*scale);
    }
    public static int height(FontRenderer font,float scale){
        if(font==null||scale<=0.0F)throw new IllegalArgumentException("font and positive scale are required");
        return (int)Math.ceil(font.FONT_HEIGHT*scale);
    }
}
