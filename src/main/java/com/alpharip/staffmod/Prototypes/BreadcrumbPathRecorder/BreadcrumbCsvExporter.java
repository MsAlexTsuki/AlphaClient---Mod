package com.alpharip.staffmod.Prototypes.BreadcrumbPathRecorder;

/** Exports ordered samples as comma-separated values. */
public final class BreadcrumbCsvExporter implements BreadcrumbPathExporter {
    public String export(BreadcrumbPath path) {
        if (path == null) throw new IllegalArgumentException("path is required.");
        StringBuilder output = new StringBuilder("sequence,timestamp,x,y,z\n");
        for (BreadcrumbPoint point : path.getPoints()) {
            BreadcrumbPosition position = point.getPosition();
            output.append(point.getSequence()).append(',').append(point.getCapturedAtMillis()).append(',')
                    .append(position.getX()).append(',').append(position.getY()).append(',')
                    .append(position.getZ()).append('\n');
        }
        return output.toString();
    }
    public BreadcrumbExportFormat getFormat() { return BreadcrumbExportFormat.CSV; }
}
