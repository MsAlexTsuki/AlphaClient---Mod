package com.alpharip.staffmod.Prototypes.Back;
import java.util.List;
public interface BackRepository { boolean add(BackRecord record,int maximum); BackRecord find(String id); List<BackRecord> all(); boolean remove(String id); void clear(); }