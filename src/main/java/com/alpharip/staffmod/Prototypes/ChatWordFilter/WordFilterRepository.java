package com.alpharip.staffmod.chatwordfilter;
import java.util.List;
public interface WordFilterRepository {
    boolean add(WordFilterRule rule); WordFilterRule get(String id); boolean remove(String id);
    List<WordFilterRule> getAll(); void clear(); int size();
}