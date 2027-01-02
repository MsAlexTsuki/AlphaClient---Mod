package com.alpharip.staffmod.accentcolorpicker;

import java.util.ArrayList;
import java.util.List;

/** Parses and exports a bounded, escaped, line-oriented palette interchange format. */
public final class AccentPaletteCodec {
    private final AccentColorFormat format = new AccentColorFormat();

    public String exportPalette(AccentPalette palette) {
        if (palette == null) { throw new IllegalArgumentException("Palette is required."); }
        StringBuilder output = new StringBuilder();
        output.append("palette|").append(escape(palette.getId())).append("|")
            .append(escape(palette.getName())).append("\n");
        for (AccentColor color : palette.getColors()) {
            output.append("color|").append(escape(color.getId())).append("|")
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
        String id = null;
        String name = null;
        List<AccentColor> colors = new ArrayList<AccentColor>();
        for (String line : lines) {
            if (line.trim().isEmpty()) { continue; }
            List<String> parts = splitEscaped(line);
            if (parts.size() == 3 && "palette".equals(parts.get(0))) {
                if (id != null) { throw new IllegalArgumentException("Duplicate palette header."); }
                id = unescape(parts.get(1));
                name = unescape(parts.get(2));
            } else if (parts.size() == 4 && "color".equals(parts.get(0))) {
                colors.add(format.parse(unescape(parts.get(1)),
                    unescape(parts.get(2)), parts.get(3)));
            } else {
                throw new IllegalArgumentException("Invalid palette line: " + line);
            }
        }
        if (id == null || id.trim().isEmpty() || name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Palette header is missing or invalid.");
        }
        return new AccentPalette(id, name, colors);
    }

    private List<String> splitEscaped(String line) {
        List<String> fields = new ArrayList<String>();
        StringBuilder field = new StringBuilder();
        boolean escaped = false;
        for (int i = 0; i < line.length(); i++) {
            char current = line.charAt(i);
            if (escaped) {
                field.append('\\').append(current);
                escaped = false;
            } else if (current == '\\\\') {
                escaped = true;
            } else if (current == '|') {
                fields.add(field.toString());
                field.setLength(0);
            } else {
                field.append(current);
            }
        }
        if (escaped) { field.append('\\'); }
        fields.add(field.toString());
        return fields;
    }

    private String escape(String value) {
        if (value == null) { return ""; }
        return value.replace("\\\\", "\\\\\\\\").replace("|", "\\\\|")
            .replace("\r", "\\\\r").replace("\n", "\\\\n");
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
            } else if (current == '\\\\') {
                escaped = true;
            } else {
                result.append(current);
            }
        }
        if (escaped) { result.append('\\'); }
        return result.toString();
    }
}