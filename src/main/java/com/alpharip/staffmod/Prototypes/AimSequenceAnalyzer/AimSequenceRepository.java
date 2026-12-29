package com.alpharip.staffmod.aimsequenceanalyzer;
import java.util.List;
/** Replaceable local storage contract. */
public interface AimSequenceRepository { boolean add(AimSequencePoint point,int maximumSamples); List<AimSequencePoint> snapshot(); int size(); void clear(); }