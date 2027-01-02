package com.alpharip.staffmod.chattriage;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
public final class TriageRouteResult {
    private final TriageResultCode code;
    private final TriageMessage message;
    private final List<TriageLane> destinations;
    private final String detail;
    public TriageRouteResult(TriageResultCode code,TriageMessage message,List<TriageLane> destinations,String detail) {
        this.code=code;
        this.message=message;
        this.destinations=Collections.unmodifiableList(new ArrayList<TriageLane>(destinations));
        this.detail=detail==null?"":detail;
    }
    public TriageResultCode getCode() {
        return code;
    }
    public TriageMessage getMessage() {
        return message;
    }
    public List<TriageLane> getDestinations() {
        return destinations;
    }
    public String getDetail() {
        return detail;
    }
    public boolean isRouted() {
        return code==TriageResultCode.ROUTED||code==TriageResultCode.MULTI_ROUTED;
    }
}
