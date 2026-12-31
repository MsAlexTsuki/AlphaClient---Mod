package com.alpharip.staffmod.prototypes.datedisplayhud;

/** Resolves the HUD anchor and keeps the text inside the scaled screen bounds. */
public final class DateDisplayRenderLayout {
    private DateDisplayRenderLayout(){}
    public static int[] resolve(DateDisplayPosition position,int screenWidth,int screenHeight,
                                int textWidth,int textHeight,int xOffset,int yOffset){
        int x,y;
        switch(position){
            case TOP_RIGHT:x=screenWidth-textWidth-xOffset;y=yOffset;break;
            case BOTTOM_LEFT:x=xOffset;y=screenHeight-textHeight-yOffset;break;
            case BOTTOM_RIGHT:x=screenWidth-textWidth-xOffset;y=screenHeight-textHeight-yOffset;break;
            case TOP_LEFT:
            default:x=xOffset;y=yOffset;
        }
        return new int[]{Math.max(0,x),Math.max(0,y)};
    }
}
