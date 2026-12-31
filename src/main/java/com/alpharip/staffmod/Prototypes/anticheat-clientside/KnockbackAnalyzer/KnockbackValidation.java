package com.alpharip.staffmod.staffops.ideas;

import java.util.ArrayList;import java.util.Collections;import java.util.List;
/** Immutable structural validation result. */
public final class KnockbackValidation {private final boolean valid;private final List<String> messages;
 public KnockbackValidation(boolean valid,List<String> messages){this.valid=valid;this.messages=Collections.unmodifiableList(new ArrayList<String>(messages==null?Collections.<String>emptyList():messages));}
 public boolean isValid(){return valid;}public List<String> getMessages(){return messages;}
}
