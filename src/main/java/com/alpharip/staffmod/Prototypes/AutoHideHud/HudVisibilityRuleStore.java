package com.alpharip.staffmod.autohidehud;

import java.util.List;

public interface HudVisibilityRuleStore {
    HudVisibilityRule find(String id); List<HudVisibilityRule> list(); boolean add(HudVisibilityRule rule); boolean update(HudVisibilityRule rule); boolean remove(String id);
}
