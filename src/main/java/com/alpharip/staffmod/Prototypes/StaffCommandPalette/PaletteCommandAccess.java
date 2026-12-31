package com.alpharip.staffmod.StaffCommandPalette;
/** Adapter boundary for the existing StaffMods authorization layer. */
public interface PaletteCommandAccess { boolean canOpenPalette();boolean canUseCommand(String permissionKey,PaletteCommandCategory category); }