package com.alpharip.staffmod.autotext;

import java.util.List;
public interface AutoTextRepository {
 AutoTextEntry find(String id); List<AutoTextEntry> list(); void save(AutoTextEntry entry); boolean remove(String id);
}