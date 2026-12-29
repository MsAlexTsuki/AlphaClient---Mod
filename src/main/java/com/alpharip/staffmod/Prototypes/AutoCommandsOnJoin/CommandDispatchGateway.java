package com.alpharip.staffmod.autocommandsonjoin;

/** Explicit host adapter boundary; this prototype supplies no Minecraft chat implementation. */
public interface CommandDispatchGateway { CommandDispatchResult dispatch(String command); }