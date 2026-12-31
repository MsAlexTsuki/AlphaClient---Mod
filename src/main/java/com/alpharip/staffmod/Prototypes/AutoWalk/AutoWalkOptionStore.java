package com.alpharip.staffmod.autowalk;

import java.util.Map; public interface AutoWalkOptionStore { void put(String key,String value); String get(String key); Map<String,String> snapshot(); }
