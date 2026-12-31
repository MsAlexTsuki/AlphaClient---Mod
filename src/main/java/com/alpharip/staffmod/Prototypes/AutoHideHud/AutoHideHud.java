package com.alpharip.staffmod.autohidehud;

/** Compatibility facade for the original configuration-only idea. */
public final class AutoHideHud {
    public boolean enabled = false;
    public String category = "HUD/accessibility";
    public String style = "default";
    private final HudVisibilityService service;

    public AutoHideHud() { this(new InMemoryHudVisibilityRuleStore()); }
    public AutoHideHud(HudVisibilityRuleStore store) { this.service = new HudVisibilityService(store); }
    public HudVisibilityService getService() { return service; }
    public HudVisibilitySnapshot snapshot() { return service.snapshot(enabled, category, style); }
    public HudVisibilityResult addRule(HudVisibilityRule rule) { return service.addRule(rule); }
    public HudVisibilityResult updateRule(HudVisibilityRule rule) { return service.updateRule(rule); }
    public HudVisibilityResult removeRule(String id) { return service.removeRule(id); }
    public HudVisibilityDecision evaluate(HudVisibilityContext context) { return service.evaluate(enabled, context); }
}
