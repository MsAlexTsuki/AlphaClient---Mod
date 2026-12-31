package com.alpharip.staffmod.Prototypes.SearchableItems;
/** Shared item-grid hit testing and cell positioning. */
public final class SIItemGridLayout {
 public int columns(int left,int right){return Math.max(1,(right-left-12)/22);}
 public int itemX(int left,int index,int columns){return left+6+(index%columns)*22;}
 public int itemY(int top,int index,int columns){return top+(index/columns)*22;}
 public int indexAt(int mouseX,int mouseY,int left,int top,int right,int bottom){if(mouseX<left||mouseX>=right||mouseY<top||mouseY>=bottom)return -1;int columns=columns(left,right);int col=(mouseX-left-6)/22;int row=(mouseY-top)/22;return col<0?-1:row*columns+col;}
}