package com.alpharip.staffmod.aimsmoothnessanalyzer;
import java.util.List;
public final class AimSmoothnessService {
 private final AimSmoothnessSettings settings;private final AimSmoothnessClock clock;private final AimSmoothnessRepository repository;
 private final AimSmoothnessValidator validator=new AimSmoothnessValidator();private final AimSmoothnessAnalyzerEngine engine=new AimSmoothnessAnalyzerEngine();private final AimSmoothnessEventHistory history=new AimSmoothnessEventHistory(256);private long index;
 public AimSmoothnessService(){this(AimSmoothnessSettings.defaults(),new SystemAimSmoothnessClock());}
 public AimSmoothnessService(AimSmoothnessSettings s,AimSmoothnessClock c){settings=s==null?AimSmoothnessSettings.defaults():s;clock=c==null?new SystemAimSmoothnessClock():c;repository=new InMemoryAimSmoothnessRepository(settings.getMaxSamples());}
 public synchronized AimSmoothnessResult record(double v){long now=clock.now();if(!validator.validValue(v)){history.add(new AimSmoothnessEvent(AimSmoothnessEvent.Type.SAMPLE_REJECTED,now,"non-finite value"));return new AimSmoothnessResult(AimSmoothnessResult.Status.INVALID_VALUE,"Value must be finite.");}
 if(!validator.validTimestamp(now))return new AimSmoothnessResult(AimSmoothnessResult.Status.INVALID_TIMESTAMP,"Timestamp must be non-negative.");
 repository.add(new AimSmoothnessSample(index++,now,v));history.add(new AimSmoothnessEvent(AimSmoothnessEvent.Type.SAMPLE_RECORDED,now,"sample accepted"));return new AimSmoothnessResult(AimSmoothnessResult.Status.ACCEPTED,"Sample recorded.");}
 public synchronized AimSmoothnessAnalysis analyze(){List<AimSmoothnessSample> s=repository.snapshot();AimSmoothnessAnalysis a=new AimSmoothnessAnalysis(s,engine.assess(s,settings));history.add(new AimSmoothnessEvent(AimSmoothnessEvent.Type.ANALYZED,clock.now(),"analysis completed"));return a;}
 public synchronized void reset(){repository.clear();history.add(new AimSmoothnessEvent(AimSmoothnessEvent.Type.RESET,clock.now(),"samples cleared"));index=0;}
 public synchronized List<AimSmoothnessEvent> events(){return history.snapshot();}
}