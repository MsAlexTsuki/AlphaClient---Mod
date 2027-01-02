package com.alpharip.staffmod.chatkeywordalerts;

import java.util.ArrayList;
import java.util.List;

/** Imports simple keyword rule lines without filesystem access. */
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
            String[] parts = line.split("\\|", -1);
            if (parts.length < 2 || parts.length > 4) {
                errors.add("Line " + (i + 1) + ": expected id|keyword|mode|caseSensitive.");
                continue;
            }
            try {
                ChatKeywordMatchMode mode = parts.length > 2 && !parts[2].trim().isEmpty()
                        ? ChatKeywordMatchMode.valueOf(parts[2].trim().toUpperCase(java.util.Locale.ROOT))
                        : ChatKeywordMatchMode.CONTAINS;
                boolean sensitive = parts.length > 3 && Boolean.parseBoolean(parts[3].trim());
                ChatKeywordRule rule = new ChatKeywordRule(parts[0], parts[1], mode,
                        sensitive, true, 0, 0L, ChatKeywordAlertAction.NOTIFICATION);
                if (controller.saveRule(rule)) imported++;
                else errors.add("Line " + (i + 1) + ": rule could not be saved.");
            } catch (RuntimeException exception) {
                errors.add("Line " + (i + 1) + ": " + exception.getMessage());
            }
        }
        return new ChatKeywordAlertImportResult(imported, errors);
    }
}