package com.alpharip.staffmod.autotip;

import java.util.List;
public interface AutoTipRepository { AutoTipRule find(String id); List<AutoTipRule> list(); void save(AutoTipRule rule); boolean remove(String id); }
