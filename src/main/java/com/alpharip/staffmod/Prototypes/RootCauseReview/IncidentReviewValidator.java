package com.alpharip.staffmod.prototypes.rootcausereview;

import java.util.ArrayList;
import java.util.List;

public final class IncidentReviewValidator {
    private IncidentReviewValidator() { }
    public static String requireText(String value,String field) { if(value==null||value.trim().isEmpty()) throw new IllegalArgumentException(field+" is required"); return value.trim(); }
    public static List<String> validate(IncidentReviewDraft d) {
        List<String> errors=new ArrayList<String>();
        if(d==null){errors.add("Incident draft is required");return errors;}
        if(blank(d.getTitle())) errors.add("Title is required");
        if(blank(d.getDescription())) errors.add("Description is required");
        if(d.getSeverity()==null) errors.add("Severity is required");
        if(d.getRootCause()==null) errors.add("Root-cause category is required");
        return errors;
    }
    private static boolean blank(String s){return s==null||s.trim().isEmpty();}
}
