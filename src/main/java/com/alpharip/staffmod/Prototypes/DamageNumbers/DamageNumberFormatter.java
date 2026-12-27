package com.alpharip.staffmod.prototypes.damagenumbers;

import java.text.DecimalFormat;

public final class DamageNumberFormatter {
    private final DecimalFormat format = new DecimalFormat("0.##");
    public String format(DamageNumber number) {
        if (number == null) return "";
        DamageNumberEvent e = number.getEvent();
        String prefix = e.getType() == DamageNumberType.HEAL ? "+" :
                e.getType() == DamageNumberType.BLOCKED ? "BLOCK " : "-";
        String value = format.format(Math.abs(e.getAmount()));
        return e.getType() == DamageNumberType.CRITICAL ? value + "!" : prefix + value;
    }
}