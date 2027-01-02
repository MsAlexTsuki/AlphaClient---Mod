package com.alpharip.staffmod.accountswitchexpansion;

import java.util.List;

/** Produces a credential-free, human-readable metadata export. */
public final class AccountSwitcherExportFormatter {
    public String format(List<AccountMetadata> entries) {
        StringBuilder output = new StringBuilder();
        output.append("account-key\talias\tgroup\tfavorite\thidden\tpinned\tlast-used\tsuccesses\tfailures\n");
        if (entries == null) return output.toString();
        for (AccountMetadata item : entries) {
            output.append(cell(item.getAccountKey())).append('\t')
                    .append(cell(item.getAlias())).append('\t')
                    .append(cell(item.getGroup())).append('\t')
                    .append(item.isFavorite()).append('\t').append(item.isHidden()).append('\t')
                    .append(item.isPinned()).append('\t').append(item.getLastUsedAt()).append('\t')
                    .append(item.getSuccessfulSwitches()).append('\t')
                    .append(item.getFailedSwitches()).append('\n');
        }
        return output.toString();
    }
    private String cell(String value) {
        if (value == null) return "";
        return value.replace("\\", "\\\\").replace("\t", "\\t")
                .replace("\r", "\\r").replace("\n", "\\n");
    }
}
