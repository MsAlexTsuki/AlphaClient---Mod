package com.alpharip.staffmod.accentcolorpicker;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public final class AccentColorService {
    private final AccentColorRepository colors;
    private final AccentPaletteRepository palettes;
    private final AccentColorSelectionRepository selections;
    private final AccentColorValidator validator = new AccentColorValidator();
    private final AccentColorSettingsValidator settingsValidator =
        new AccentColorSettingsValidator();
    private final AccentColorFormat format = new AccentColorFormat();
    private final AccentPaletteCodec codec = new AccentPaletteCodec();
    private AccentColorSettings settings;

    public AccentColorService(AccentColorSettings settings, AccentColorRepository colors,
            AccentPaletteRepository palettes, AccentColorSelectionRepository selections) {
        if (colors == null || palettes == null || selections == null) {
            throw new IllegalArgumentException("Repositories are required.");
        }
        AccentColorSettingsValidation validation = settingsValidator.validate(settings);
        if (!validation.isValid()) {
            throw new IllegalArgumentException(validation.getErrors().toString());
        }
        this.settings = settings;
        this.colors = colors;
        this.palettes = palettes;
        this.selections = selections;
    }

    public synchronized AccentColorResult addColor(AccentColor color) {
        if (!settings.isEnabled()) {
            return result(AccentColorResultCode.DISABLED, "Picker is disabled.", 0);
        }
        String error = validator.validate(color, settings.getMaximumNameLength());
        if (error != null) { return result(AccentColorResultCode.INVALID_INPUT, error, 0); }
        if (colors.get(color.getId()) == null && colors.size() >= settings.getMaximumColors()) {
            return result(AccentColorResultCode.CAPACITY_REACHED, "Color capacity reached.", 0);
        }
        if (settings.isRequireUniqueHex() && duplicateHex(color, null)) {
            return result(AccentColorResultCode.DUPLICATE_COLOR,
                "An identical RGBA color already exists.", 0);
        }
        boolean added = colors.put(color);
        return result(added ? AccentColorResultCode.CREATED : AccentColorResultCode.UPDATED,
            added ? "Color created." : "Color updated.", 1);
    }

    public synchronized AccentColorResult removeColor(String id) {
        if (!colors.remove(id)) {
            return result(AccentColorResultCode.NOT_FOUND, "Color not found.", 0);
        }
        if (id.equals(selections.getSelectedId())) { selections.setSelectedId(null); }
        selections.setFavorite(id, false);
        return result(AccentColorResultCode.REMOVED, "Color removed.", 1);
    }

    public synchronized AccentColorResult selectColor(String id) {
        if (colors.get(id) == null) {
            return result(AccentColorResultCode.NOT_FOUND, "Color not found.", 0);
        }
        selections.setSelectedId(id);
        selections.addRecent(id, settings.getMaximumRecentColors());
        return result(AccentColorResultCode.SELECTED, "Color selected.", 1);
    }

    public synchronized AccentColorResult setFavorite(String id, boolean favorite) {
        if (colors.get(id) == null) {
            return result(AccentColorResultCode.NOT_FOUND, "Color not found.", 0);
        }
        selections.setFavorite(id, favorite);
        return result(favorite ? AccentColorResultCode.FAVORITED
            : AccentColorResultCode.UNFAVORITED, "Favorite state updated.", 1);
    }

    public synchronized AccentColorResult createPalette(String id, String name,
            List<String> colorIds) {
        if (id == null || id.trim().isEmpty() || name == null || name.trim().isEmpty()
                || name.length() > settings.getMaximumNameLength()
                || colorIds == null || colorIds.isEmpty()) {
            return result(AccentColorResultCode.INVALID_INPUT, "Palette fields are invalid.", 0);
        }
        if (palettes.get(id) == null && palettes.getAll().size() >= settings.getMaximumPalettes()) {
            return result(AccentColorResultCode.CAPACITY_REACHED, "Palette capacity reached.", 0);
        }
        List<AccentColor> paletteColors = new ArrayList<AccentColor>();
        for (String colorId : colorIds) {
            AccentColor color = colors.get(colorId);
            if (color == null) {
                return result(AccentColorResultCode.NOT_FOUND, "Unknown color: " + colorId, 0);
            }
            paletteColors.add(color);
        }
        palettes.put(new AccentPalette(id, name, paletteColors));
        return result(AccentColorResultCode.PALETTE_CREATED, "Palette saved.", paletteColors.size());
    }

    public synchronized AccentColorResult removePalette(String id) {
        return palettes.remove(id)
            ? result(AccentColorResultCode.PALETTE_REMOVED, "Palette removed.", 1)
            : result(AccentColorResultCode.NOT_FOUND, "Palette not found.", 0);
    }

    public synchronized AccentColorResult importPalette(String text) {
        if (!settings.isEnabled()) {
            return result(AccentColorResultCode.DISABLED, "Picker is disabled.", 0);
        }
        try {
            AccentPalette palette = codec.importPalette(text);
            if (palette.getName().length() > settings.getMaximumNameLength()) {
                return result(AccentColorResultCode.INVALID_INPUT, "Palette name is too long.", 0);
            }
            if (palettes.get(palette.getId()) == null
                    && palettes.getAll().size() >= settings.getMaximumPalettes()) {
                return result(AccentColorResultCode.CAPACITY_REACHED, "Palette capacity reached.", 0);
            }
            int newColorCount = 0;
            Set<String> importedIds = new HashSet<String>();
            List<AccentColor> existingColors = colors.getAll();
            for (AccentColor color : palette.getColors()) {
                String error = validator.validate(color, settings.getMaximumNameLength());
                if (error != null) { return result(AccentColorResultCode.INVALID_INPUT, error, 0); }
                if (!importedIds.add(color.getId())) {
                    return result(AccentColorResultCode.INVALID_INPUT,
                        "Palette contains duplicate color IDs.", 0);
                }
                if (colors.get(color.getId()) == null) { newColorCount++; }
                if (settings.isRequireUniqueHex() && duplicateHex(color, palette.getColors())) {
                    return result(AccentColorResultCode.DUPLICATE_COLOR,
                        "Palette contains a duplicate RGBA color.", 0);
                }
            }
            if (colors.size() + newColorCount > settings.getMaximumColors()) {
                return result(AccentColorResultCode.CAPACITY_REACHED, "Color capacity reached.", 0);
            }
            for (AccentColor color : palette.getColors()) { colors.put(color); }
            palettes.put(palette);
            return result(AccentColorResultCode.IMPORTED, "Palette imported.",
                palette.getColors().size());
        } catch (IllegalArgumentException exception) {
            return result(AccentColorResultCode.INVALID_INPUT, exception.getMessage(), 0);
        }
    }

    public synchronized String exportPalette(String id) {
        AccentPalette palette = palettes.get(id);
        if (palette == null) { throw new IllegalArgumentException("Palette not found."); }
        return codec.exportPalette(palette);
    }

    public synchronized AccentColorSnapshot snapshot() {
        return new AccentColorSnapshot(settings, colors.get(selections.getSelectedId()),
            colors.getAll(), palettes.getAll(), selections.getRecentIds(),
            selections.getFavoriteIds());
    }

    public synchronized List<AccentColor> search(String query) {
        return new AccentColorSearch().search(colors.getAll(), query);
    }

    public synchronized AccentColor createVariant(String sourceId,
            AccentThemeVariant variant, String newId) {
        AccentColor source = colors.get(sourceId);
        if (source == null) { throw new IllegalArgumentException("Source color not found."); }
        AccentColor derived = new AccentThemeVariantGenerator().create(source, variant, newId);
        AccentColorResult result = addColor(derived);
        if (result.getCode() != AccentColorResultCode.CREATED
                && result.getCode() != AccentColorResultCode.UPDATED) {
            throw new IllegalArgumentException(result.getMessage());
        }
        return derived;
    }

    public synchronized void applyPreset(AccentPreset preset, String paletteId) {
        if (preset == null || paletteId == null || paletteId.trim().isEmpty()) {
            throw new IllegalArgumentException("Preset and palette ID are required.");
        }
        if (palettes.get(paletteId) == null
                && palettes.getAll().size() >= settings.getMaximumPalettes()) {
            throw new IllegalArgumentException("Palette capacity reached.");
        }
        List<AccentColor> presetColors = new ArrayList<AccentColor>();
        int index = 0;
        for (String hex : preset.getHexColors()) {
            presetColors.add(format.parse(paletteId + "-" + index,
                preset.getDisplayName() + " " + (index + 1), hex));
            index++;
        }
        int newCount = 0;
        for (AccentColor color : presetColors) {
            if (colors.get(color.getId()) == null) { newCount++; }
        }
        if (colors.size() + newCount > settings.getMaximumColors()) {
            throw new IllegalArgumentException("Color capacity reached.");
        }
        for (AccentColor color : presetColors) { colors.put(color); }
        palettes.put(new AccentPalette(paletteId, preset.getDisplayName(), presetColors));
    }

    public synchronized void updateSettings(AccentColorSettings next) {
        AccentColorSettingsValidation validation = settingsValidator.validate(next);
        if (!validation.isValid()) {
            throw new IllegalArgumentException(validation.getErrors().toString());
        }
        settings = next;
    }

    private boolean duplicateHex(AccentColor candidate, List<AccentColor> incoming) {
        for (AccentColor existing : colors.getAll()) {
            if (!existing.getId().equals(candidate.getId()) && sameRgba(existing, candidate)) {
                return true;
            }
        }
        if (incoming != null) {
            for (AccentColor other : incoming) {
                if (other != candidate && !other.getId().equals(candidate.getId())
                        && sameRgba(other, candidate)) { return true; }
            }
        }
        return false;
    }

    private boolean sameRgba(AccentColor first, AccentColor second) {
        return first.getRed() == second.getRed() && first.getGreen() == second.getGreen()
            && first.getBlue() == second.getBlue() && first.getAlpha() == second.getAlpha();
    }

    private AccentColorResult result(AccentColorResultCode code, String message, int count) {
        return new AccentColorResult(code, message, count);
    }
}