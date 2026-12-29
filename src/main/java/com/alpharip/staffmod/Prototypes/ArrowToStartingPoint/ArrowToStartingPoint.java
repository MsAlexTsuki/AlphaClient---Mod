package com.alpharip.staffmod.arrowtostartingpoint;
/** Original configuration facade. */
public class ArrowToStartingPoint { public boolean enabled=true,showDistance=true,showDirection=true; public ArrowNavigationSettings createSettings(){return new ArrowNavigationSettings(enabled,showDistance,showDirection);} }