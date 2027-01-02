package com.alpharip.staffmod.chatmanager;

/** Describes a module's result without performing UI, audio or network side effects. */
public enum ChatModuleAction {
    PASS,
    CONSUME,
    TRANSFORM,
    ALERT,
    ERROR
}