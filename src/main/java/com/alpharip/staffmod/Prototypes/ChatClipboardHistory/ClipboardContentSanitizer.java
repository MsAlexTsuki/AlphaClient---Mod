package com.alpharip.staffmod.chatclipboardhistory;

/** Strategy for preparing copied text before it is retained in history. */
public interface ClipboardContentSanitizer {
    String sanitize(String text);
}
