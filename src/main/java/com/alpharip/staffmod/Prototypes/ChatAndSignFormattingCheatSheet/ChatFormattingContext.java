package com.alpharip.staffmod.staffops.ideas;

/** Describes the intended chat reference context; it does not send chat messages. */
public final class ChatFormattingContext {
    public String getName() { return "Chat"; }
    public String getDescription() {
        return "Reference for legacy chat formatting sequences. Actual acceptance depends on the client, server, and chat component path.";
    }
}
