package com.alpharip.staffmod.alphadetectioncore;

/** Metadata/lifecycle contract only; detection execution belongs to a separately supplied implementation. */ public interface DetectionComponent { DetectionComponentDescriptor getDescriptor(); default void onRegistered(){} default void onUnregistered(){} }
