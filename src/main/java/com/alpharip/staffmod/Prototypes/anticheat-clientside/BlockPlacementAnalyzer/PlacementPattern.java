package com.alpharip.staffmod.blockplacementanalyzer;
public final class PlacementPattern {private final PlacementCoordinate coordinate;private final int occurrences;public PlacementPattern(PlacementCoordinate c,int n){coordinate=c;occurrences=n;}public PlacementCoordinate getCoordinate(){return coordinate;}public int getOccurrences(){return occurrences;}}
