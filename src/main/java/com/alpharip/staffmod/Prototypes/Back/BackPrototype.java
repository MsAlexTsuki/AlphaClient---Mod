package com.alpharip.staffmod.Prototypes.Back;
/** Composition root for the standalone Back record-management prototype. */
public final class BackPrototype {
 private final BackSettings settings; private final BackRepository repository; private final BackEventLog eventLog; private final BackService service;
 public BackPrototype(){this(new BackSettings(),new InMemoryBackRepository(),new BackEventLog(250));}
 public BackPrototype(BackSettings settings,BackRepository repository,BackEventLog eventLog){if(settings==null||repository==null||eventLog==null)throw new IllegalArgumentException("Dependencies are required");this.settings=settings;this.repository=repository;this.eventLog=eventLog;this.service=new BackService(settings,repository,eventLog);}
 public BackSettings getSettings(){return settings;} public BackRepository getRepository(){return repository;} public BackEventLog getEventLog(){return eventLog;} public BackService getService(){return service;}
}