package com.alpharip.staffmod.prototypes.borderlessfullscreen;

/** Platform boundary. A real implementation must delegate to the native window system. */
public interface WindowBackend {
    WindowState getCurrentState();
    boolean apply(WindowRequest request, DisplayInfo display);
    boolean restore(WindowState state);
}
