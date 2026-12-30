package com.alpharip.staffmod.prototypes.anticheatclientside.detectionevidencebuilder;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
/** Collects caller-supplied evidence notes without interpreting them. */
public class DetectionEvidenceBuilder {
 public static final class EvidenceItem {
  public final long timestampMillis; public final String category; public final String description;
  public EvidenceItem(long timestampMillis,String category,String description){
   this.timestampMillis=timestampMillis; this.category=category==null?"":category;
   this.description=description==null?"":description;
  }
 }
 private final List<EvidenceItem> evidence=new ArrayList<EvidenceItem>();
 public synchronized void add(long timestampMillis,String category,String description){evidence.add(new EvidenceItem(timestampMillis,category,description));}
 public synchronized List<EvidenceItem> getEvidence(){return Collections.unmodifiableList(new ArrayList<EvidenceItem>(evidence));}
 public synchronized void clear(){evidence.clear();}
 public DetectionEvidenceReviewResult review(DetectionEvidenceReviewSettings settings){return new DetectionEvidenceReviewService().review(this,settings);}
}
