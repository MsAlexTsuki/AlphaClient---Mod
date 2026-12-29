package com.alpharip.staffmod.autotip;

/** Host boundary; no Minecraft command implementation is supplied. */
public interface AutoTipDispatchGateway { AutoTipDispatchResult dispatch(String command); }
