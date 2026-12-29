package com.alpharip.staffmod.alphacombatcore;

public final class CombatStatistic { private final String name,unit; private final double value; private final long timestamp; public CombatStatistic(String name,double value,String unit,long timestamp){this.name=name;this.value=value;this.unit=unit;this.timestamp=timestamp;} public String getName(){return name;} public double getValue(){return value;} public String getUnit(){return unit;} public long getTimestamp(){return timestamp;} }
