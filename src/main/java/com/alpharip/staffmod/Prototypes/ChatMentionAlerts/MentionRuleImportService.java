package com.alpharip.staffmod.chatmentionalerts;

import java.util.ArrayList;
import java.util.List;

/** Imports simple id|token|mode|type|priority|cooldown definitions. */
public final class MentionRuleImportService {
    public MentionRuleImportResult importLines(String text, ChatMentionAlertService service) {
        if (text == null || service == null) throw new IllegalArgumentException("Text and service are required.");
        int imported = 0;
        List<String> errors = new ArrayList<String>();
        String[] lines = text.split("\\r?\\n");
        for (int i = 0; i < lines.length; i++) {
            String line = lines[i].trim();
            if (line.isEmpty() || line.startsWith("#")) continue;
            String[] parts = line.split("\\|", -1);
            if (parts.length != 6) { errors.add("Line " + (i + 1) + ": expected 6 fields."); continue; }
            try {
                MentionRule rule = new MentionRule(parts[0], parts[1], "", MentionMatchMode.valueOf(parts[2]),
                        MentionAlertType.valueOf(parts[3]), Integer.parseInt(parts[4]), true, false,
                        Long.parseLong(parts[5]));
                if (service.saveRule(rule)) imported++;
                else errors.add("Line " + (i + 1) + ": rule was rejected by validation or capacity limits.");
            } catch (RuntimeException exception) {
                errors.add("Line " + (i + 1) + ": invalid enum, number or rule value.");
            }
        }
        return new MentionRuleImportResult(imported, errors);
    }
}