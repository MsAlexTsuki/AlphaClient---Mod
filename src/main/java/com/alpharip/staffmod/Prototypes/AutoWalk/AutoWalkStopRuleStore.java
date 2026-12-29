package com.alpharip.staffmod.autowalk;

import java.util.List; public interface AutoWalkStopRuleStore { AutoWalkStopRule find(String id); List<AutoWalkStopRule> list(); void save(AutoWalkStopRule rule); boolean remove(String id); }
