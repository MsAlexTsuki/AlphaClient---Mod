package com.alpharip.staffmod.airmovementanalyzer;

import java.util.ArrayList; import java.util.Collections; import java.util.List;

/** Orchestrates raw observations and descriptive analysis without game integration. */
public final class AirMovementAnalysisService {
    private final AirMovementObservationStore store; private final AirMovementObservationValidator validator=new AirMovementObservationValidator(); private final AirMovementStatisticsCalculator calculator=new AirMovementStatisticsCalculator(); private final AirMovementTrendAnalyzer trendAnalyzer=new AirMovementTrendAnalyzer(); private final List<AirMovementEvent> events=new ArrayList<AirMovementEvent>(); private long sequence;
    public AirMovementAnalysisService(AirMovementObservationStore store){if(store==null)throw new IllegalArgumentException("Store is required.");this.store=store;}
    public synchronized AirMovementResult addObservation(double value){if(!validator.isValid(value)){record(AirMovementEventType.OBSERVATION_REJECTED,"Non-finite observation rejected.");return new AirMovementResult(AirMovementResultCode.REJECTED_INVALID_VALUE,"Observation must be finite.");}boolean added=store.append(new AirMovementObservation(++sequence,System.currentTimeMillis(),value));if(!added)return new AirMovementResult(AirMovementResultCode.REJECTED_INVALID_VALUE,"Store rejected observation.");record(AirMovementEventType.OBSERVATION_ADDED,"Observation accepted.");return new AirMovementResult(AirMovementResultCode.ACCEPTED,"Observation accepted.");}
    public synchronized List<Double> getObservationValues(){List<Double> out=new ArrayList<Double>();for(AirMovementObservation o:store.list())out.add(o.getValue());return Collections.unmodifiableList(out);}
    public synchronized int getObservationCount(){return store.size();} public synchronized AirMovementStatistics getStatistics(){return calculator.calculate(store.list());}
    public synchronized AirMovementAnalysisSnapshot snapshot(){List<AirMovementObservation> values=store.list();return new AirMovementAnalysisSnapshot(values,calculator.calculate(values),trendAnalyzer.analyze(values,0.0D),events);}
    public synchronized void clear(){store.clear();sequence=0;events.clear();record(AirMovementEventType.CLEARED,"Observations cleared.");}
    private void record(AirMovementEventType type,String message){events.add(new AirMovementEvent(type,System.currentTimeMillis(),message));while(events.size()>100)events.remove(0);}
}
