package com.alpharip.staffmod.SafePointPointer;
/** Adapter boundary for reading the local player and world. */
public interface PlayerPositionSource { /** Return null when player/world is unavailable. */ PlayerPosition getCurrentPosition(); }
