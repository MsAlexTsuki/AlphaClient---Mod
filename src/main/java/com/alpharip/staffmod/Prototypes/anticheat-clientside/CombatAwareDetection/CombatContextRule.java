package com.alpharip.staffmod.prototypes.anticheat.combataware;
public final class CombatContextRule {public final String id,key,expected;public final CombatContextOperator operator;
 public CombatContextRule(String id,String key,CombatContextOperator op,String expected){if(id==null||id.trim().isEmpty()||key==null||key.trim().isEmpty()||op==null)throw new IllegalArgumentException("Rule id, key and operator are required.");
 this.id=id.trim();this.key=key.trim();operator=op;this.expected=expected;}}