package com.alpharip.staffmod.Prototypes.anticheat_clientside.PacketOrderAnalyzer;
/** Selects adjacent transitions by direction. */
public final class PacketOrderQuery {
 public enum Direction { INCREASING, EQUAL, DECREASING }
 private final Direction direction;public PacketOrderQuery(Direction direction){if(direction==null)throw new IllegalArgumentException("Direction is required.");this.direction=direction;}public Direction getDirection(){return direction;}
}