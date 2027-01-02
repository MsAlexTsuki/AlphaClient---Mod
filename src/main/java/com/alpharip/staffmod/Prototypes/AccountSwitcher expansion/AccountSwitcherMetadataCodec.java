package com.alpharip.staffmod.accountswitchexpansion;

import java.util.ArrayList;
import java.util.List;

/** Parses the bounded, credential-free TSV metadata interchange format. */
public final class AccountSwitcherMetadataCodec {
    public List<AccountMetadata> parse(String text, int maximumEntries) {
        if (text == null || text.length() > 262144 || maximumEntries < 1) {
            throw new IllegalArgumentException("Import text or entry limit is invalid.");
        }
        String[] lines = text.split("\\r?\\n");
        if (lines.length == 0 || !"account-key\\talias\\tgroup\\tfavorite\\thidden\\tpinned\\tlast-used\\tsuccesses\\tfailures".equals(lines[0])) {
            throw new IllegalArgumentException("Metadata export header is invalid.");
        }
        List<AccountMetadata> result = new ArrayList<AccountMetadata>();
        for (int i = 1; i < lines.length; i++) {
            if (lines[i].trim().isEmpty()) continue;
            String[] cells = lines[i].split("\\t", -1);
            if (cells.length != 9) throw new IllegalArgumentException("Invalid metadata row " + (i + 1) + ".");
            String key = unescape(cells[0]);
            if (key.trim().isEmpty()) throw new IllegalArgumentException("Account key is missing.");
            result.add(new AccountMetadata(key, unescape(cells[1]), unescape(cells[2]),
                    parseBoolean(cells[3]), parseBoolean(cells[4]), parseBoolean(cells[5]),
                    parseLong(cells[6]), parseInt(cells[7]), parseInt(cells[8]),
                    "", java.util.Collections.<String>emptyList()));
            if (result.size() > maximumEntries) throw new IllegalArgumentException("Import capacity exceeded.");
        }
        return result;
    }
    private boolean parseBoolean(String value) {
        if ("true".equalsIgnoreCase(value)) return true;
        if ("false".equalsIgnoreCase(value)) return false;
        throw new IllegalArgumentException("Invalid boolean value.");
    }
    private long parseLong(String value) {
        try { long parsed = Long.parseLong(value); if (parsed < 0) throw new NumberFormatException(); return parsed; }
        catch (NumberFormatException exception) { throw new IllegalArgumentException("Invalid timestamp."); }
    }
    private int parseInt(String value) {
        try { int parsed = Integer.parseInt(value); if (parsed < 0) throw new NumberFormatException(); return parsed; }
        catch (NumberFormatException exception) { throw new IllegalArgumentException("Invalid counter."); }
    }
    private String unescape(String value) {
        StringBuilder result = new StringBuilder();
        boolean escaped = false;
        for (int i = 0; i < value.length(); i++) {
            char c = value.charAt(i);
            if (escaped) {
                if (c == 't') result.append('\t');
                else if (c == 'r') result.append('\r');
                else if (c == 'n') result.append('\n');
                else result.append(c);
                escaped = false;
            } else if (c == '\\\\') escaped = true;
            else result.append(c);
        }
        if (escaped) result.append('\\');
        return result.toString();
    }
}
