package com.alpharip.staffmod.prototypes.assisttracker;

import java.text.DecimalFormat;

public final class AssistFormatter {
    private static final DecimalFormat DAMAGE = new DecimalFormat("0.0");

    private AssistFormatter() { }

    public static String damage(double value) { return DAMAGE.format(value); }

    public static String summary(AssistRecord record) {
        return record.getAssistantName() + " assisted on " + record.getVictimName()
                + " (" + damage(record.getContributedDamage()) + " damage)";
    }
}
