package com.alpharip.staffmod.prototypes.datedisplayhud;

/** Local edit model used by the demonstration settings screen. */
public final class DateDisplayGuiModel {
    private DateDisplayConfigBuilder builder;
    public DateDisplayGuiModel(DateDisplayConfig initial){
        if(initial==null)throw new IllegalArgumentException("initial config is required");
        builder=initial.toBuilder();
    }
    public void toggleEnabled(){builder.setEnabled(!build().isEnabled());}
    public void cycleFormat(){DateDisplayFormat[] a=DateDisplayFormat.values();builder.setFormat(a[(build().getFormat().ordinal()+1)%a.length]);}
    public void cycleStyle(){DateDisplayStyle[] a=DateDisplayStyle.values();builder.setStyle(a[(build().getStyle().ordinal()+1)%a.length]);}
    public void cyclePosition(){DateDisplayPosition[] a=DateDisplayPosition.values();builder.setPosition(a[(build().getPosition().ordinal()+1)%a.length]);}
    public void cycleColor(){DateDisplayColor[] a=DateDisplayColor.values();builder.setColor(a[(build().getColor().ordinal()+1)%a.length]);}
    public void toggleBackground(){builder.setBackground(!build().hasBackground());}
    public DateDisplayConfig build(){return builder.build();}
}
