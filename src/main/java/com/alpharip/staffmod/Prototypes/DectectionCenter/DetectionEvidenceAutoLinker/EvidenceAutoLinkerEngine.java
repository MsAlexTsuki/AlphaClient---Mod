package com.alpharip.staffmod.detectioncenter.evidenceautolinker;
/** Feature-specific domain algorithms for DetectionEvidenceAutoLinker: case and time-window evidence candidate matching. */
public final class EvidenceAutoLinkerEngine {
 public java.util.List<EvidenceAutoLinkerRecord> candidates(java.util.List<EvidenceAutoLinkerRecord> records,String caseId,long fromMillis,long toMillis){
 java.util.List<EvidenceAutoLinkerRecord> out=new java.util.ArrayList<EvidenceAutoLinkerRecord>();String id=caseId==null?"":caseId.toLowerCase(java.util.Locale.ROOT);
 if(records!=null)for(EvidenceAutoLinkerRecord r:records)if(r!=null&&r.getTimestampMillis()>=fromMillis&&r.getTimestampMillis()<=toMillis&&r.getPayload().toLowerCase(java.util.Locale.ROOT).contains(id))out.add(r);
 return java.util.Collections.unmodifiableList(out);
}
}