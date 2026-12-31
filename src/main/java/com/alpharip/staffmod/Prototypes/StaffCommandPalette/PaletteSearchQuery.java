package com.alpharip.staffmod.StaffCommandPalette;
import java.util.Locale;
public final class PaletteSearchQuery {
 private final String text;private final PaletteCommandCategory category;private final boolean favoritesOnly;
 public PaletteSearchQuery(String t,PaletteCommandCategory c,boolean f){text=t==null?"":t.trim().toLowerCase(Locale.ROOT);category=c;favoritesOnly=f;}
 public String getText(){return text;}public PaletteCommandCategory getCategory(){return category;}public boolean isFavoritesOnly(){return favoritesOnly;}
}