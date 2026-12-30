package com.alpharip.staffmod.detectioncenter.heatmap;
import java.util.*;
import java.util.concurrent.atomic.AtomicLong;
/** Feature service joining record validation, bounded storage, querying and analytics for DetectionHeatmap. */
public final class HeatmapService {
 private final HeatmapRepository repository; private final AtomicLong sequence=new AtomicLong();
 public HeatmapService(){this(2000);} public HeatmapService(int capacity){repository=new HeatmapRepository(capacity);}
 public HeatmapRecord record(String kind,String payload,long timestampMillis){
  HeatmapRecord value=new HeatmapRecord("Heatmap-"+sequence.incrementAndGet(),kind,timestampMillis,payload);
  if(!repository.save(value))throw new IllegalStateException("Could not store DetectionHeatmap record");
  return value;
 }
 public HeatmapRecord recordCell(long timestampMillis, String cellKey, long amount){return record(cellKey, Long.toString(amount), timestampMillis);}
 public List<HeatmapRecord> search(HeatmapQuery query){return repository.query(query);}
 public List<HeatmapRecord> snapshot(){return repository.snapshot();}
 public HeatmapAnalytics.Report analyze(){return new HeatmapAnalytics().analyze(repository.snapshot());}
 public int size(){return repository.size();}
 public void clear(){repository.clear();}
 public HeatmapRepository getRepository(){return repository;}
}