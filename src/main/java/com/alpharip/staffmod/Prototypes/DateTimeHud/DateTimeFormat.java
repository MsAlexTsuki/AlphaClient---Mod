package com.alpharip.staffmod.prototypes.datetimehud;
public enum DateTimeFormat { ISO("ISO","yyyy-MM-dd"), NUMERIC("Numeric","dd/MM/yyyy"), LONG("Long","MMMM d, uuuu"), US("US","MM/dd/yyyy"), CUSTOM("Custom","");
 private final String label,pattern;DateTimeFormat(String l,String p){label=l;pattern=p;}public String getLabel(){return label;}public String getPattern(){return pattern;}
}
