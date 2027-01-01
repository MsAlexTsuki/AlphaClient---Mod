package com.alpharip.staffmod.prototypes.breakglass;

import java.util.UUID;

/** Generates UUID request identifiers. */
public final class UuidBreakGlassIdGenerator implements BreakGlassIdGenerator {
    @Override
    public String nextId() { return UUID.randomUUID().toString(); }
}
