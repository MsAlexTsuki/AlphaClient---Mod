package com.alpharip.staffmod.staffops.ideas;

/** Describes the intended sign reference context; it does not edit or submit signs. */
public final class SignFormattingContext {
    public String getName() { return "Signs"; }
    public String getDescription() {
        return "Reference for formatting while preparing sign text. Actual rendering and acceptance depend on the sign editor, serialization, and server validation.";
    }
}
