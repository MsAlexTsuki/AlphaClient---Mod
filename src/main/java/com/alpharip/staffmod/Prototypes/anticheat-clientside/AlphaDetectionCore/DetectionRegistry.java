package com.alpharip.staffmod.alphadetectioncore;

import java.util.List; public interface DetectionRegistry { boolean add(DetectionComponent c); DetectionComponent get(String id); boolean remove(String id); boolean setEnabled(String id,boolean enabled); List<DetectionComponentRecord> all(); void clear(); }
