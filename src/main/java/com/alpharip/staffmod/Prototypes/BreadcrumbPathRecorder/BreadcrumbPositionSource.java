package com.alpharip.staffmod.Prototypes.BreadcrumbPathRecorder;

/** Runtime adapter boundary for player position and current world context. */
public interface BreadcrumbPositionSource {
    BreadcrumbPosition getPosition();
    BreadcrumbWorldContext getWorldContext();
}
