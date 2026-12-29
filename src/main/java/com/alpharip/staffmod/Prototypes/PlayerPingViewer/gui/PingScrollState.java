package com.alpharip.staffmod.Prototypes.PlayerPingViewer.gui;
final class PingScrollState {
    private int offset;
    void scroll(int rows,int total,int visible){offset+=rows;clamp(total,visible);}
    void clamp(int total,int visible){offset=Math.max(0,Math.min(offset,Math.max(0,total-visible)));}
    void reset(){offset=0;} int getOffset(){return offset;}
}
