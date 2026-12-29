package com.alpharip.staffmod.autotext;

public final class AutoTextQuery {
 private final String category,style,contains;
 public AutoTextQuery(String c,String s,String q){category=c;style=s;contains=q;}
 public String getCategory(){return category;}public String getStyle(){return style;}public String getContains(){return contains;}
}