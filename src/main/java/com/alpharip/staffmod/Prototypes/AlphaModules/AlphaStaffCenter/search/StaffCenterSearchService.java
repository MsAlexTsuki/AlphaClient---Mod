package com.alpharip.staffmod.Prototypes.AlphaStaffCenter.search;

import com.alpharip.staffmod.Prototypes.AlphaStaffCenter.model.StaffPanelDescriptor;
import com.alpharip.staffmod.Prototypes.AlphaStaffCenter.registry.StaffPanelRegistry;
import java.util.ArrayList; import java.util.List;

public final class StaffCenterSearchService {
    private final StaffPanelRegistry registry;
    public StaffCenterSearchService(StaffPanelRegistry registry) {
        if(registry==null) throw new IllegalArgumentException("Registry is required."); this.registry=registry;
    }
    public synchronized List<StaffPanelDescriptor> search(StaffCenterSearchQuery query) {
        StaffCenterSearchQuery q=query==null?new StaffCenterSearchQuery("",null):query;
        List<StaffPanelDescriptor> result=new ArrayList<StaffPanelDescriptor>();
        for(StaffPanelDescriptor panel:registry.all()) {
            boolean category=q.getCategory()==null||panel.getCategory()==q.getCategory();
            String haystack=(panel.getId()+" "+panel.getTitle()+" "+panel.getDescription()).toLowerCase();
            if(category&&(q.getText().isEmpty()||haystack.contains(q.getText()))) result.add(panel);
        }
        return result;
    }
}