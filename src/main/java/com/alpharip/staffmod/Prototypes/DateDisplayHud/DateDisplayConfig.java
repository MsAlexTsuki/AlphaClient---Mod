package com.alpharip.staffmod.prototypes.datedisplayhud;

/** Immutable local presentation settings for the date HUD. */
public final class DateDisplayConfig {
    private final boolean enabled;
    private final DateDisplayFormat format;
    private final DateDisplayStyle style;
    private final DateDisplayPosition position;
    private final DateDisplayColor color;
    private final float scale;
    private final int xOffset;
    private final int yOffset;
    private final boolean background;
    private final String customPattern;

    DateDisplayConfig(DateDisplayConfigBuilder b) {
        enabled=b.enabled; format=b.format; style=b.style; position=b.position; color=b.color;
        scale=b.scale; xOffset=b.xOffset; yOffset=b.yOffset; background=b.background;
        customPattern=b.customPattern;
    }
    public boolean isEnabled(){return enabled;}
    public DateDisplayFormat getFormat(){return format;}
    public DateDisplayStyle getStyle(){return style;}
    public DateDisplayPosition getPosition(){return position;}
    public DateDisplayColor getColor(){return color;}
    public float getScale(){return scale;}
    public int getXOffset(){return xOffset;}
    public int getYOffset(){return yOffset;}
    public boolean hasBackground(){return background;}
    public String getCustomPattern(){return customPattern;}
    public DateDisplayConfigBuilder toBuilder(){return new DateDisplayConfigBuilder(this);}
}
