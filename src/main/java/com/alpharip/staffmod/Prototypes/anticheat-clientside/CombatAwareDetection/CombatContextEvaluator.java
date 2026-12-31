package com.alpharip.staffmod.prototypes.anticheat.combataware;
public final class CombatContextEvaluator {public CombatContextMatch evaluate(CombatContext c,CombatContextRule r){if(c==null||r==null)return new CombatContextMatch("","",null,false,"Context and rule are required.");
 String v=c.get(r.key);boolean ok=false;String d="";switch(r.operator){case EXISTS:ok=v!=null;break;case EQUALS:ok=v!=null&&v.equals(r.expected);break;
 case NOT_EQUALS:ok=v!=null&&!v.equals(r.expected);break;case CONTAINS:ok=v!=null&&r.expected!=null&&v.contains(r.expected);break;
 case NUMBER_GREATER_THAN:case NUMBER_LESS_THAN:try{double a=Double.parseDouble(v),b=Double.parseDouble(r.expected);ok=r.operator==CombatContextOperator.NUMBER_GREATER_THAN?a>b:a<b;}catch(Exception ex){d="Numeric comparison requires numeric values.";}break;}
 return new CombatContextMatch(r.id,r.key,v,ok,d);}}