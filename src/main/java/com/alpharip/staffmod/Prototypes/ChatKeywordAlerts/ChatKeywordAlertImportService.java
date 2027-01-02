package com.alpharip.staffmod.chatkeywordalerts;

import java.util.ArrayList;
import java.util.List;

/** Imports escaped pipe-delimited keyword rule lines without filesystem access. */
public final class ChatKeywordAlertImportService {
    public ChatKeywordAlertImportResult importLines(String text, ChatKeywordAlertController controller) {
        if (controller == null) throw new IllegalArgumentException("Controller is required.");
        List<String> errors = new ArrayList<String>();
        if (text == null) {
            errors.add("Input is required.");
            return new ChatKeywordAlertImportResult(0, errors);
        }
        int imported = 0;
        String[] lines = text.split("\\r?\\n");
        for (int i = 0; i < lines.length; i++) {
            String line = lines[i].trim();
            if (line.isEmpty() || line.startsWith("#")) continue;
            List<String> parts = splitEscaped(line);
            if (parts.size() < 2 || parts.size() > 4) {
                errors.add("Line " + (i + 1) + ": expected id|keyword|mode|caseSensitive.");
                continue;
            }
            try {
                ChatKeywordMatchMode mode = parts.size() > 2 && !parts.get(2).trim().isEmpty()
                        ? ChatKeywordMatchMode.valueOf(parts.get(2).trim().toUpperCase(java.util.Locale.ROOT))
                        : ChatKeywordMatchMode.CONTAINS;
                boolean sensitive = parts.size() > 3 && Boolean.parseBoolean(parts.get(3).trim());
                ChatKeywordRule rule = new ChatKeywordRule(parts.get(0), parts.get(1), mode,
                        sensitive, true, 0, 0L, ChatKeywordAlertAction.NOTIFICATION);
                if (controller.saveRule(rule)) imported++;
                else errors.add("Line " + (i + 1) + ": rule could not be saved.");
            } catch (RuntimeException exception) {
                errors.add("Line " + (i + 1) + ": " + exception.getMessage());
            }
        }
        return new ChatKeywordAlertImportResult(imported, errors);
    }

    private List<String> splitEscaped(String line) {
        List<String> fields = new ArrayList<String>();
        StringBuilder field = new StringBuilder();
        boolean escaped = false;
        for (int i = 0; i < line.length(); i++) {
            char current = line.charAt(i);
            if (escaped) {
                if (current == 'n') field.append('\n');
                else if (current == 'r') field.append('\r');
                else field.append(current);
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
        if (escaped) field.append('\\\\');
        fields.add(field.toString());
        return fields;
    }
}