package com.alpharip.staffmod.Prototypes.BackUpMinecraftOptions;
public final class BackupSettings {
 private final int backups,options,keyLength,valueLength,nameLength;
 public BackupSettings(){this(50,2000,256,8192,80);}
 public BackupSettings(int b,int o,int k,int v,int n){if(b<1||o<1||k<1||v<0||n<1)throw new IllegalArgumentException("Invalid limits");backups=b;options=o;keyLength=k;valueLength=v;nameLength=n;}
 public int getMaximumBackups(){return backups;} public int getMaximumOptions(){return options;} public int getMaximumKeyLength(){return keyLength;} public int getMaximumValueLength(){return valueLength;} public int getMaximumNameLength(){return nameLength;}
}