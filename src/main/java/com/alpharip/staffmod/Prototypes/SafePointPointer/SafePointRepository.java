package com.alpharip.staffmod.SafePointPointer;
/** Storage boundary for the active safe point. */
public interface SafePointRepository { SafePoint get(); void set(SafePoint point); void clear(); }
