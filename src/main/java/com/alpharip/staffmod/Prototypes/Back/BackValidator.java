package com.alpharip.staffmod.Prototypes.Back;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
/** Central validation for caller-supplied record text. */
public final class BackValidator {
 public List<String> validate(String text,int maxLength){List<String> errors=new ArrayList<String>();if(text==null)errors.add("Record text is required");else if(text.trim().isEmpty())errors.add("Record text cannot be blank");else if(text.length()>maxLength)errors.add("Record exceeds the configured length limit");return Collections.unmodifiableList(errors);}
}