package com.alpharip.staffmod.chattriage;
import java.util.ArrayList;
import java.util.List;
public final class TriageSettingsValidator {
    public TriageSettingsValidation validate(TriageSettings settings) {
        List<String> errors=new ArrayList<String>();
        if(settings==null)errors.add("Settings are required");
        else {
            if(settings.getMaxMessageLength()<1)errors.add("Maximum message length must be positive");
            if(settings.getDefaultLaneCapacity()<1)errors.add("Lane capacity must be positive");
            if(settings.getKillWindowMillis()<0)errors.add("Kill aggregation window cannot be negative");
            if(settings.getMaxKillEntries()<1)errors.add("Kill aggregation capacity must be positive");
        }
        return new TriageSettingsValidation(errors);
    }
}
