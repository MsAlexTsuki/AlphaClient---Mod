package com.alpharip.staffmod.prototypes.blockcontaineraccess;

public enum ContainerAccessReason {
    INVALID_CONTEXT,
    POLICY_DISABLED,
    BYPASS,
    RATE_LIMITED,
    RULE_ALLOW,
    RULE_DENY,
    DEFAULT_ALLOW,
    DEFAULT_DENY
}
