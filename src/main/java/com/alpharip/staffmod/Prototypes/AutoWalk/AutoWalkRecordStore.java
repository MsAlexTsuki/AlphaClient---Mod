package com.alpharip.staffmod.autowalk;

import java.util.List; public interface AutoWalkRecordStore { void add(String value); List<AutoWalkRecord> list(); List<AutoWalkRecord> search(String query); void clear(); }
