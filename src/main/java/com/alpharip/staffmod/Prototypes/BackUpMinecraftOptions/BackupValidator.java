package com.alpharip.staffmod.Prototypes.BackUpMinecraftOptions;
import java.util.Map;
public final class BackupValidator {private final BackupSettings settings;public BackupValidator(BackupSettings s){if(s==null)throw new IllegalArgumentException("Settings required");settings=s;}
 public String validateName(String n){if(n==null||n.trim().isEmpty())return "Backup name is empty";if(n.length()>settings.getMaximumNameLength())return "Backup name is too long";return null;}
 public String validateSnapshot(OptionSnapshot s){if(s==null)return "Snapshot missing";if(s.size()>settings.getMaximumOptions())return "Too many options";for(Map.Entry<String,String>e:s.getValues().entrySet()){if(e.getKey().trim().isEmpty()||e.getKey().length()>settings.getMaximumKeyLength())return "Invalid option key";if(e.getValue().length()>settings.getMaximumValueLength())return "Option value too long: "+e.getKey();}return null;}
}