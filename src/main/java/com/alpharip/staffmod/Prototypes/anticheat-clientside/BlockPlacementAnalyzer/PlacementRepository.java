package com.alpharip.staffmod.blockplacementanalyzer;
import java.util.List;public interface PlacementRepository {boolean save(PlacementBatch b);PlacementBatch find(String id);List<PlacementBatch> list();boolean remove(String id);void clear();}
