package com.alpharip.staffmod.staffops.ideas;
/**
 * Compatibility entry point retained at the original package path.
 * The expanded implementation lives in the ChatTimestampMod prototype package.
 */
public final class ChatTimestampMod {
    private final com.alpharip.staffmod.chattimestampmod.ChatTimestampService service;
    private final com.alpharip.staffmod.chattimestampmod.ChatTimestampEventAdapter adapter;
    public ChatTimestampMod() {
        service=new com.alpharip.staffmod.chattimestampmod.ChatTimestampService(
                com.alpharip.staffmod.chattimestampmod.ChatTimestampConfig.defaults(),
                new com.alpharip.staffmod.chattimestampmod.SystemChatTimestampClock());
        adapter=new com.alpharip.staffmod.chattimestampmod.ChatTimestampEventAdapter(service);
    }
    public com.alpharip.staffmod.chattimestampmod.ChatTimestampService getService() { return service; }
    public com.alpharip.staffmod.chattimestampmod.ChatTimestampEventAdapter getAdapter() { return adapter; }
}
