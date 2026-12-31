package com.alpharip.staffmod.prototypes.blockcontaineraccess;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Supplies example container rules for local prototype setup. */
public final class ContainerAccessDefaults {
    private ContainerAccessDefaults() {
    }

    public static List<ContainerAccessRule> examples() {
        List<ContainerAccessRule> rules = new ArrayList<ContainerAccessRule>();
        rules.add(new ContainerAccessRuleBuilder()
                .id("owner-only-chest-open")
                .priority(100)
                .decision(ContainerAccessDecision.DENY)
                .action(ContainerAccessAction.OPEN)
                .type("minecraft:chest")
                .ownerOnly(true)
                .message("This container is restricted to its owner.")
                .build());
        rules.add(new ContainerAccessRuleBuilder()
                .id("restrict-chest-break")
                .priority(90)
                .decision(ContainerAccessDecision.DENY)
                .action(ContainerAccessAction.BREAK)
                .type("minecraft:chest")
                .message("Container breaking is restricted.")
                .build());
        return Collections.unmodifiableList(rules);
    }
}
