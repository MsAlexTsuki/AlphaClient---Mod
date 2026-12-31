package com.alpharip.staffmod.prototypes.datedisplayhud;

/** Builder for immutable date HUD settings. */
public final class DateDisplayConfigBuilder {
    boolean enabled;
    DateDisplayFormat format;
    DateDisplayStyle style;
    DateDisplayPosition position;
    DateDisplayColor color;
    float scale;
    int xOffset;
    int yOffset;
    boolean background;
    String customPattern;

    public DateDisplayConfigBuilder() {
        enabled=false; format=DateDisplayFormat.ISO; style=DateDisplayStyle.DATE;
        position=DateDisplayPosition.TOP_LEFT; color=DateDisplayColor.WHITE;
        scale=1.0F; xOffset=6; yOffset=6; background=false; customPattern="yyyy-MM-dd";
    }
    DateDisplayConfigBuilder(DateDisplayConfig c) {
        enabled=c.isEnabled(); format=c.getFormat(); style=c.getStyle(); position=c.getPosition();
        color=c.getColor(); scale=c.getScale(); xOffset=c.getXOffset(); yOffset=c.getYOffset();
        background=c.hasBackground(); customPattern=c.getCustomPattern();
    }
    public DateDisplayConfigBuilder setEnabled(boolean v){enabled=v;return this;}
    public DateDisplayConfigBuilder setFormat(DateDisplayFormat v){format=v;return this;}
    public DateDisplayConfigBuilder setStyle(DateDisplayStyle v){style=v;return this;}
    public DateDisplayConfigBuilder setPosition(DateDisplayPosition v){position=v;return this;}
    public DateDisplayConfigBuilder setColor(DateDisplayColor v){color=v;return this;}
    public DateDisplayConfigBuilder setScale(float v){scale=v;return this;}
    public DateDisplayConfigBuilder setOffsets(int x,int y){xOffset=x;yOffset=y;return this;}
    public DateDisplayConfigBuilder setBackground(boolean v){background=v;return this;}
    public DateDisplayConfigBuilder setCustomPattern(String v){customPattern=v;return this;}
    public DateDisplayConfig build(){DateDisplayConfig c=new DateDisplayConfig(this);DateDisplayValidator.validate(c);return c;}
}
