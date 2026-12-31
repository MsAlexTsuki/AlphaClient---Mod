package com.alpharip.staffmod.Prototypes.PlayerPingViewer.gui;
import com.alpharip.staffmod.Prototypes.PlayerPingViewer.format.PingFormatter;
import com.alpharip.staffmod.Prototypes.PlayerPingViewer.model.PlayerPing;
import net.minecraft.client.gui.*;
import java.util.List;
final class PingListRenderer {
    static final int ROW_HEIGHT=13;
    void draw(FontRenderer font,List<PlayerPing> players,int offset,int rows,int x,int y,int width){
        for(int i=0;i<rows&&offset+i<players.size();i++){
            PlayerPing p=players.get(offset+i);int top=y+i*ROW_HEIGHT;
            Gui.drawRect(x,top,x+width,top+ROW_HEIGHT-1,0x80000000);
            String value=PingFormatter.value(p);int valueX=x+width-4-font.getStringWidth(value);
            font.drawString(font.trimStringToWidth(p.getName(),valueX-x-10),x+4,top+2,0xFFFFFF);
            font.drawString(value,valueX,top+2,p.getQuality().getColor());
        }
    }
}
