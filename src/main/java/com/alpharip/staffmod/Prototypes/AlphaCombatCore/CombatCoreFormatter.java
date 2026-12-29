package com.alpharip.staffmod.alphacombatcore;

public final class CombatCoreFormatter { public String format(CombatStatisticSummary s){if(s==null)return "No statistic.";return s.getName()+": average="+s.getAverage()+" "+(s.getUnit()==null?"":s.getUnit())+", min="+s.getMin()+", max="+s.getMax()+", samples="+s.getCount();} public String format(CombatSession s){if(s==null)return "No session.";return s.getLabel()+" ["+s.getId()+"] "+(s.isActive()?"ACTIVE":"CLOSED");} }
