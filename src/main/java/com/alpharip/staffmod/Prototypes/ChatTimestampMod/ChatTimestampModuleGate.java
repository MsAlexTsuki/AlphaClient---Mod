package com.alpharip.staffmod.chattimestampmod;
/** Keeps module availability checks outside the formatter/service layer. */
public interface ChatTimestampModuleGate {
    boolean isAvailableAndUnlocked();
}
