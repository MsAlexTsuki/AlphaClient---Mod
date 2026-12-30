package com.alpharip.staffmod.prototypes.anticheatclientside.detectionevidencebuilder;
import java.util.ArrayList; import java.util.Collections; import java.util.List;
/** Immutable validation diagnostics. */
public final class DetectionEvidenceReviewValidation {
 private final List<String> messages;
 public DetectionEvidenceReviewValidation(List<String> messages){this.messages=Collections.unmodifiableList(new ArrayList<String>(messages==null?Collections.<String>emptyList():messages));}
 public boolean isValid(){return messages.isEmpty();} public List<String> getMessages(){return messages;}
}
