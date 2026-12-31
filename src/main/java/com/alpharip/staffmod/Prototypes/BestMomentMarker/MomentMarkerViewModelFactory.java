package com.alpharip.staffmod.Prototypes.BestMomentMarker;
import java.util.*;
/** Converts stored markers to renderer-neutral display rows. */
public final class MomentMarkerViewModelFactory {
    public List<MomentMarkerViewModel> create(MomentMarkerSnapshot snapshot) {
        List<MomentMarkerViewModel> rows=new ArrayList<MomentMarkerViewModel>();
        if(snapshot==null)return Collections.unmodifiableList(rows);
        for(MomentMarkerEntry e:snapshot.getEntries())rows.add(new MomentMarkerViewModel(e.getId(), e.getTimestamp(), e.getLabel(), String.valueOf(e.getTimestamp())));
        return Collections.unmodifiableList(rows);
    }
}
