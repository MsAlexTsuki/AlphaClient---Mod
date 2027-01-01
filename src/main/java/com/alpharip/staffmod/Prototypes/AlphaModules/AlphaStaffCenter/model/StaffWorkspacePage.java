package com.alpharip.staffmod.Prototypes.AlphaStaffCenter.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public final class StaffWorkspacePage {
    private final String id, title;
    private final List<String> panelIds;
    private final List<StaffPanelPlacement> placements;

    public StaffWorkspacePage(String id, String title, List<String> panelIds) {
        this(id, title, panelIds, null);
    }

    public StaffWorkspacePage(String id, String title, List<String> panelIds, List<StaffPanelPlacement> placements) {
        if (id == null || id.trim().isEmpty() || title == null || title.trim().isEmpty()) {
            throw new IllegalArgumentException("Page id and title are required.");
        }
        this.id = id.trim();
        this.title = title.trim();

        List<String> panelCopy = new ArrayList<String>();
        if (panelIds != null) {
            for (String panelId : panelIds) {
                if (panelId != null && !panelId.trim().isEmpty() && !panelCopy.contains(panelId.trim())) {
                    panelCopy.add(panelId.trim());
                }
            }
        }
        this.panelIds = Collections.unmodifiableList(panelCopy);

        List<StaffPanelPlacement> placementCopy = new ArrayList<StaffPanelPlacement>();
        if (placements != null) {
            for (StaffPanelPlacement placement : placements) {
                if (placement != null && this.id.equals(placement.getPageId())
                        && this.panelIds.contains(placement.getPanelId())) {
                    placementCopy.add(placement);
                }
            }
        }
        this.placements = Collections.unmodifiableList(placementCopy);
    }

    public String getId() { return id; }
    public String getTitle() { return title; }
    public List<String> getPanelIds() { return panelIds; }
    public List<StaffPanelPlacement> getPlacements() { return placements; }
}