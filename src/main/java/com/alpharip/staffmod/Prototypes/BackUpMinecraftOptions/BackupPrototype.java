package com.alpharip.staffmod.Prototypes.BackUpMinecraftOptions;
public final class BackupPrototype {
 private final BackupSettings settings; private final BackupRepository repository; private final BackupHistory history; private final BackupEventLog events; private final BackupService service;
 public BackupPrototype(){this(new BackupSettings(),new InMemoryBackupRepository(),new BackupHistory(100),new BackupEventLog(200));}
 public BackupPrototype(BackupSettings s,BackupRepository r,BackupHistory h,BackupEventLog e){if(s==null||r==null||h==null||e==null)throw new IllegalArgumentException("Dependencies required");settings=s;repository=r;history=h;events=e;service=new BackupService(s,r,h,e);}
 public BackupSettings getSettings(){return settings;} public BackupRepository getRepository(){return repository;} public BackupHistory getHistory(){return history;} public BackupEventLog getEvents(){return events;} public BackupService getService(){return service;}
}