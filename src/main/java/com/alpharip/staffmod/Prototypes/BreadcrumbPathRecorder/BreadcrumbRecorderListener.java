package com.alpharip.staffmod.Prototypes.BreadcrumbPathRecorder;

/** Observer contract for recorder lifecycle events. */
public interface BreadcrumbRecorderListener {
    void onRecorderEvent(BreadcrumbRecorderEvent event);
}
