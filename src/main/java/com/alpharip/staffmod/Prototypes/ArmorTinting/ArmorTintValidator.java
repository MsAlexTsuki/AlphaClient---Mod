package com.alpharip.staffmod.armortinting;
public final class ArmorTintValidator {
 public void validateProfileId(String id){if(id==null||!id.matches("[A-Za-z0-9_-]{1,48}"))throw new IllegalArgumentException("Profile ID must contain 1 to 48 letters, digits, underscores, or hyphens.");}
 public void validateName(String n){if(n==null||n.trim().isEmpty()||n.trim().length()>48)throw new IllegalArgumentException("Name must contain 1 to 48 characters.");}
}