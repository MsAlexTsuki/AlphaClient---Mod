package com.alpharip.staffmod.alphacombatcore;

public final class CombatStatisticValidator { public boolean isValid(String name,double value){return name!=null&&!name.trim().isEmpty()&&!Double.isNaN(value)&&!Double.isInfinite(value);} }
