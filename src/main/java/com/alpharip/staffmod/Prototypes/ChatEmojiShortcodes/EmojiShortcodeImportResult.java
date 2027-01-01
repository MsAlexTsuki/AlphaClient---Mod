package com.alpharip.staffmod.chatemojishortcodes;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
/** Immutable summary of line-oriented catalogue import. */
public final class EmojiShortcodeImportResult {
    private final int importedCount;
    private final List<String> errors;
    public EmojiShortcodeImportResult(int importedCount,List<String> errors){
        this.importedCount=importedCount;
        this.errors=Collections.unmodifiableList(new ArrayList<String>(errors==null?Collections.<String>emptyList():errors));
    }
    public int getImportedCount(){return importedCount;}
    public List<String> getErrors(){return errors;}
    public boolean isSuccessful(){return errors.isEmpty();}
    public boolean hasImportedEntries(){return importedCount>0;}
}