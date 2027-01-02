package com.alpharip.staffmod.accentcolorpicker;

import java.util.List;

public final class AccentColorController {
    private final AccentColorService service;

    public AccentColorController(AccentColorService service) {
        if (service == null) { throw new IllegalArgumentException("Service is required."); }
        this.service = service;
    }

    public AccentColorResult addColor(AccentColor color) { return service.addColor(color); }
    public AccentColorResult removeColor(String id) { return service.removeColor(id); }
    public AccentColorResult selectColor(String id) { return service.selectColor(id); }
    public AccentColorResult setFavorite(String id, boolean favorite) {
        return service.setFavorite(id, favorite);
    }
    public AccentColorResult createPalette(String id, String name, List<String> colorIds) {
        return service.createPalette(id, name, colorIds);
    }
    public AccentColorResult removePalette(String id) { return service.removePalette(id); }
    public AccentColorResult importPalette(String text) { return service.importPalette(text); }
    public String exportPalette(String id) { return service.exportPalette(id); }
    public List<AccentColor> search(String query) { return service.search(query); }
    public AccentColor createVariant(String sourceId, AccentThemeVariant variant, String newId) {
        return service.createVariant(sourceId, variant, newId);
    }
    public void applyPreset(AccentPreset preset, String paletteId) {
        service.applyPreset(preset, paletteId);
    }
    public AccentColorSnapshot snapshot() { return service.snapshot(); }
    public void updateSettings(AccentColorSettings settings) { service.updateSettings(settings); }
}