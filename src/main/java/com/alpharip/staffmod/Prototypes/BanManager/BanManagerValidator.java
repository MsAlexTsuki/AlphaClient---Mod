package com.alpharip.staffmod.Prototypes.BanManager;

import java.util.ArrayList; import java.util.List;
/** Validates only fields supplied to this local record prototype. */
public final class BanManagerValidator {
    public BanManagerValidation validate(BanRequest r) {
        List<BanManagerIssue> issues=new ArrayList<BanManagerIssue>();
        if(r==null){issues.add(new BanManagerIssue("REQUEST_REQUIRED","A ban request is required."));return new BanManagerValidation(issues);}
        required(issues,"ID_REQUIRED",r.getId(),"A record ID is required.");
        required(issues,"TARGET_ID_REQUIRED",r.getTargetId(),"A target ID is required.");
        required(issues,"TARGET_NAME_REQUIRED",r.getTargetName(),"A target name is required.");
        required(issues,"REASON_REQUIRED",r.getReason(),"A reason is required.");
        required(issues,"ACTOR_REQUIRED",r.getActorId(),"An actor ID is required.");
        if(r.getDuration()==null) issues.add(new BanManagerIssue("DURATION_REQUIRED","A duration is required."));
        if(r.getCreatedAtMillis()<0L) issues.add(new BanManagerIssue("INVALID_TIMESTAMP","Creation timestamp cannot be negative."));
        return new BanManagerValidation(issues);
    }
    private void required(List<BanManagerIssue> out,String code,String value,String message){if(value==null||value.trim().isEmpty())out.add(new BanManagerIssue(code,message));}
}
