package com.alpharip.staffmod.Prototypes.AppealEvidenceViewer;
import java.util.List;
public interface EvidenceRepository {
 boolean add(EvidenceItem item,EvidenceEvent event);
 EvidenceItem find(String evidenceId);
 List<EvidenceItem> findAll();
 List<EvidenceEvent> events(String evidenceId);
 boolean update(EvidenceItem expected,EvidenceItem replacement,EvidenceEvent event);
}
