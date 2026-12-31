package com.alpharip.staffmod.prototypes.blockcounterhud;
public interface BlockCounterEventAdapter {
    BlockCounterInventorySnapshot captureInventory(Object clientContext);
    BlockCounterVisibilityContext visibility(Object clientContext);
    int screenWidth(Object clientContext);
    int screenHeight(Object clientContext);
    int measureText(String text);
    int lineHeight();
    boolean debugVisible(Object clientContext);
    void draw(Object clientContext, BlockCounterRenderModel model);
}
