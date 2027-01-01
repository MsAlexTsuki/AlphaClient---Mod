package com.alpharip.staffmod.Prototypes.AlphaStaffUtilitiesCore;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
public final class UtilitySearchService {
    public List<UtilityModuleSnapshot> search(UtilityCoreSnapshot snapshot, UtilitySearchQuery query) {
        if (snapshot == null || query == null) throw new IllegalArgumentException("snapshot and query are required");
        List<UtilityModuleSnapshot> found = new ArrayList<UtilityModuleSnapshot>();
        for (UtilityModuleSnapshot module : snapshot.getModules()) {
            UtilityModuleDescriptor d = module.getDescriptor();
            if (query.getCategory() != null && d.getCategory() != query.getCategory()) continue;
            String haystack = (d.getName() + " " + d.getDescription() + " " + d.getId()).toLowerCase(Locale.ROOT);
            if (query.getText().isEmpty() || haystack.contains(query.getText())) found.add(module);
        }
        return Collections.unmodifiableList(found);
    }
}
