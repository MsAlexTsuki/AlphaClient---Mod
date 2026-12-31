package com.alpharip.staffmod.autotext;

public final class AutoTextFormatter {
 public AutoTextPreview preview(AutoTextSelection selection,AutoTextService service,boolean enabled){if(selection==null||service==null)throw new IllegalArgumentException("selection and service");if(!enabled)throw new IllegalStateException("AutoText is disabled.");AutoTextEntry e=service.find(selection.getEntryId());if(e==null)throw new IllegalArgumentException("Entry not found.");return new AutoTextPreview(e.getId(),e.getText());}
 public String describe(AutoTextEntry e){if(e==null)throw new IllegalArgumentException("entry");return e.getId()+" ["+e.getCategory()+" / "+e.getStyle()+"]";}
}