package com.alpharip.staffmod.Prototypes.anticheat_clientside.PacketTimingAnalyzer;
public final class PacketTimingQuery {public enum Direction{INCREASING,EQUAL,DECREASING}private final Direction direction;public PacketTimingQuery(Direction d){if(d==null)throw new IllegalArgumentException("Direction required");direction=d;}public Direction getDirection(){return direction;}}
