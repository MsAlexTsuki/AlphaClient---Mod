package com.alpharip.staffmod.prototypes.blockitemuse;

/** Checks optional target type and identifier restrictions. */
public final class UseTargetPolicy {
    public boolean matches(UseTarget target, UseTargetType type, String id) {
        if (target == null) {
            return false;
        }
        if (type != null && type != target.getType()) {
            return false;
        }
        return id == null || id.equals(target.getId());
    }
}
