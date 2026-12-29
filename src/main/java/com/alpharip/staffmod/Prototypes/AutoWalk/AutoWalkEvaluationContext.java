package com.alpharip.staffmod.autowalk;

import java.util.*; /** Caller-supplied state only; this class does not read Minecraft objects. */
public final class AutoWalkEvaluationContext { private final List<AutoWalkStopSignal> signals; private final long timestampMillis;
 public AutoWalkEvaluationContext(List<AutoWalkStopSignal> signals,long timestamp){this.signals=signals==null?Collections.<AutoWalkStopSignal>emptyList():Collections.unmodifiableList(new ArrayList<AutoWalkStopSignal>(signals));timestampMillis=timestamp;}
 public List<AutoWalkStopSignal> getSignals(){return signals;} public long getTimestampMillis(){return timestampMillis;}
}
