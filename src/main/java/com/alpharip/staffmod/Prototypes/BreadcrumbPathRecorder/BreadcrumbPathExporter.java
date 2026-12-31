package com.alpharip.staffmod.Prototypes.BreadcrumbPathRecorder;

/** Common export contract for completed paths. */
public interface BreadcrumbPathExporter {
    String export(BreadcrumbPath path);
    BreadcrumbExportFormat getFormat();
}
