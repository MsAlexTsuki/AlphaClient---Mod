package com.alpharip.staffmod.armortinting;
public final class ArmorColor {
 private final int red,green,blue;
 public ArmorColor(int r,int g,int b){if(r<0||r>255||g<0||g>255||b<0||b>255)throw new IllegalArgumentException("RGB channels must be between 0 and 255.");red=r;green=g;blue=b;}
 public int getRed(){return red;}public int getGreen(){return green;}public int getBlue(){return blue;}public int toRgb(){return(red<<16)|(green<<8)|blue;}
 public String toHex(){return String.format("#%02X%02X%02X",red,green,blue);}
 @Override public boolean equals(Object o){if(!(o instanceof ArmorColor))return false;ArmorColor c=(ArmorColor)o;return red==c.red&&green==c.green&&blue==c.blue;}
 @Override public int hashCode(){return toRgb();}@Override public String toString(){return toHex();}
}