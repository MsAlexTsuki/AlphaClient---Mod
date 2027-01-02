package com.alpharip.staffmod.accentcolorpicker;

import java.util.ArrayList;
import java.util.List;

/** Parses and exports a deliberately simple, line-oriented palette interchange format. */
public final class AccentPaletteCodec {
    private final AccentColorFormat format = new AccentColorFormat();

    public String exportPalette(AccentPalette palette) {
        StringBuilder output = new StringBuilder();
        output.append("palette=").append(palette.getId()).append("|")
            .append(escape(palette.getName())).append("\n");
        for (AccentColor color : palette.getColors()) {
            output.append("color=").append(color.getId()).append("|")
                .append(escape(color.getName())).append("|")
                .append(format.toHex(color, true)).append("\n");
        }
        return output.toString();
    }

    public AccentPalette importPalette(String text) {
        if (text == null || text.length() > 65536) {
            throw new IllegalArgumentException("Palette text is missing or too large.");
        }
        String[] lines = text.split("\\r?\\n");
        String id = null, name = null;
        List<AccentColor> colors = new ArrayList<AccentColor>();
        for (String line : lines) {
            if (line.trim().isEmpty()) { continue; }
            String[] parts = line.split("\\|", -1);
            if (parts.length == 3 && "palette".equals(parts[0])) {
                id = parts[1];
                name = unescape(parts[2]);
            } else if (parts.length == 4 && "color".equals(parts[0])) {
                colors.add(format.parse(parts[1], unescape(parts[2]), parts[3]));
            } else {
                throw new IllegalArgumentException("Invalid palette line: " + line);
            }
        }
        if (id == null || name == null) {
            throw new IllegalArgumentException("Palette header is missing.");
        }
        return new AccentPalette(id, name, colors);
    }

    private String escape(String value) {
        return value.replace("\\", "\\\\").replace("|", "\\|")
            .replace("\r", "\\r").replace("\n", "\\n");
    }
    private String unescape(String value) {
        StringBuilder result = new StringBuilder();
        boolean escaped = false;
        for (int i = 0; i < value.length(); i++) {
            char current = value.charAt(i);
            if (escaped) {
                if (current == 'n') { result.append('\n'); }
                else if (current == 'r') { result.append('\r'); }
                else { result.append(current); }
                escaped = false;
            } else if (current == '\\\\') { escaped = true; }
            else { result.append(current); }
        }
        if (escaped) { result.append('\\'); }
        return result.toString();
    }
}