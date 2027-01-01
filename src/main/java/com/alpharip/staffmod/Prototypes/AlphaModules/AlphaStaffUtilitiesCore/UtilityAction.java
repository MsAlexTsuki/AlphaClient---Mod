package com.alpharip.staffmod.Prototypes.AlphaStaffUtilitiesCore;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

/** Immutable action request; handlers must validate action-specific arguments. */
public final class UtilityAction {
    private final String id, type, requestedBy;
    private final Map<String, String> arguments;
    public UtilityAction(String id, String type, String requestedBy, Map<String, String> arguments) {
        this.id = UtilityText.require(id, "id");
        this.type = UtilityText.require(type, "type");
        this.requestedBy = UtilityText.require(requestedBy, "requestedBy");
        this.arguments = Collections.unmodifiableMap(new LinkedHashMap<String, String>(
                arguments == null ? Collections.<String, String>emptyMap() : arguments));
    }
    public String getId() { return id; }
    public String getType() { return type; }
    public String getRequestedBy() { return requestedBy; }
    public Map<String, String> getArguments() { return arguments; }
}
