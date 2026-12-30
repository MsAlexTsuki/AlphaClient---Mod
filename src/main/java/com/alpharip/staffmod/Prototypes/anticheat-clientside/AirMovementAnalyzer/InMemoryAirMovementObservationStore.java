package com.alpharip.staffmod.airmovementanalyzer;

import java.util.ArrayList; import java.util.Collections; import java.util.List;

/** Synchronized bounded in-memory storage; no file or network persistence. */
public final class InMemoryAirMovementObservationStore implements AirMovementObservationStore {
    private final int capacity; private final List<AirMovementObservation> values=new ArrayList<AirMovementObservation>();
    public InMemoryAirMovementObservationStore(){this(10000);} public InMemoryAirMovementObservationStore(int capacity){if(capacity<1)throw new IllegalArgumentException("Capacity must be positive.");this.capacity=capacity;}
    public synchronized boolean append(AirMovementObservation o){if(o==null)return false;if(values.size()==capacity)values.remove(0);values.add(o);return true;}
    public synchronized List<AirMovementObservation> list(){return Collections.unmodifiableList(new ArrayList<AirMovementObservation>(values));}
    public synchronized void clear(){values.clear();} public synchronized int size(){return values.size();}
}
