package com.alpharip.staffmod.chatwordfilter;
import java.util.List;
public interface WordFilterRecordRepository { void add(WordFilterRecord record,int capacity); List<WordFilterRecord> getAll(); void clear(); }