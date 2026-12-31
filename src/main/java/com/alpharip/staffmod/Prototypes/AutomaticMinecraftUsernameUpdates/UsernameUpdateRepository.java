package com.alpharip.staffmod.automaticminecraftusernameupdates;

import java.util.List;
/** Replaceable local persistence boundary for current identities and change records. */
public interface UsernameUpdateRepository {UsernameIdentity findCurrent(String accountKey);void saveCurrent(UsernameIdentity identity);void addRecord(UsernameUpdateRecord record);List<UsernameUpdateRecord> getRecords();List<UsernameIdentity> getIdentities();void clear();}
