package com.alpharip.staffmod.prototypes.anticheatclientside.detectionthresholdprofiles;
import java.util.ArrayList; import java.util.Collections; import java.util.List;
/** Immutable validation diagnostics for a threshold-profile snapshot. */
public final class DetectionThresholdProfileValidation {
 private final List<String> messages;
 public DetectionThresholdProfileValidation(List<String> messages){this.messages=Collections.unmodifiableList(new ArrayList<String>(messages==null?Collections.<String>emptyList():messages));}
 public boolean isValid(){return messages.isEmpty();} public List<String> getMessages(){return messages;}
}
