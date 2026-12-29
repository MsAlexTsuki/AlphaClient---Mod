package com.alpharip.staffmod.prototypes.attackindicator;
public final class AttackIndicatorCalculator {
 public AttackIndicatorSnapshot calculate(float strength,long timestamp){if(!AttackIndicatorValidator.isValidStrength(strength))return AttackIndicatorSnapshot.invalid(timestamp);return AttackIndicatorSnapshot.valid(strength,Math.max(0,Math.min(100,Math.round(strength*100.0F))),timestamp);}
}