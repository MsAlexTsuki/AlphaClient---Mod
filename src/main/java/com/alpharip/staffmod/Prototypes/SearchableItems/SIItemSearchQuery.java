package com.alpharip.staffmod.Prototypes.SearchableItems;
/** Immutable item search and filter parameters. */
public final class SIItemSearchQuery {
 private final String text,category; private final boolean favouritesOnly;
 public SIItemSearchQuery(String t,String c,boolean f){text=t==null?"":t.trim().toLowerCase();category=c==null?"*":c;favouritesOnly=f;}
 public String getText(){return text;} public String getCategory(){return category;} public boolean isFavouritesOnly(){return favouritesOnly;}
}