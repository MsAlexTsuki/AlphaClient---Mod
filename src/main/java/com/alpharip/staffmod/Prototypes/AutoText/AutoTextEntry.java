package com.alpharip.staffmod.autotext;

/** Immutable user-defined text snippet. */
public final class AutoTextEntry {
 private final String id,text,category,style; private final long createdAt,updatedAt;
 public AutoTextEntry(String id,String text,String category,String style,long createdAt,long updatedAt){this.id=id;this.text=text;this.category=category;this.style=style;this.createdAt=createdAt;this.updatedAt=updatedAt;}
 public String getId(){return id;}public String getText(){return text;}public String getCategory(){return category;}public String getStyle(){return style;}public long getCreatedAt(){return createdAt;}public long getUpdatedAt(){return updatedAt;}
}