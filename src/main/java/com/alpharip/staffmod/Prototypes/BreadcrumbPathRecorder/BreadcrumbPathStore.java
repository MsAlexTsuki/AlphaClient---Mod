package com.alpharip.staffmod.Prototypes.BreadcrumbPathRecorder;

import java.util.List;
/** Persistence boundary for completed paths. */
public interface BreadcrumbPathStore {
    void save(BreadcrumbPath path);
    BreadcrumbPath find(String id);
    List<BreadcrumbPath> getAll();
    boolean delete(String id);
    void clear();
}
