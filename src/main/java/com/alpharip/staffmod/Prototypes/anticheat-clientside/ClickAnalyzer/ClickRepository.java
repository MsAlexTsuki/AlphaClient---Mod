package com.alpharip.staffmod.clickanalyzer;
import java.util.List;public interface ClickRepository {boolean save(ClickSession s);ClickSession find(String id);List<ClickSession> list();boolean remove(String id);void clear();}
