package com.alpharip.staffmod.prototypes.enchantglinttuner;

public enum GlintIntensity {
    SUBTLE(0.45F), NORMAL(1.0F), STRONG(1.45F), MAXIMUM(2.0F);
    private final float value;
    GlintIntensity(float value) { this.value = value; }
    public float getValue() { return value; }
}
