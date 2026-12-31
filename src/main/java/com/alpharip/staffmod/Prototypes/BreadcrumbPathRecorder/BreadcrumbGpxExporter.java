package com.alpharip.staffmod.Prototypes.BreadcrumbPathRecorder;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.TimeZone;

/** GPX export; Minecraft x/z/y are placeholders, not geographic GPS coordinates. */
public final class BreadcrumbGpxExporter implements BreadcrumbPathExporter {
    public String export(BreadcrumbPath path) {
        if (path == null) throw new IllegalArgumentException("path is required.");
        StringBuilder output = new StringBuilder();
        output.append("<?xml version=\"1.0\" encoding=\"UTF-8\"?>\n");
        output.append("<gpx version=\"1.1\" creator=\"AlphaClient BreadcrumbPathRecorder\" ");
        output.append("xmlns=\"http://www.topografix.com/GPX/1/1\">\n<trk><name>");
        output.append(escape(path.getName())).append("</name><trkseg>\n");
        for (BreadcrumbPoint point : path.getPoints()) {
            BreadcrumbPosition position = point.getPosition();
            output.append("<trkpt lat=\"").append(position.getZ()).append("\" lon=\"")
                    .append(position.getX()).append("\"><ele>").append(position.getY())
                    .append("</ele><time>").append(formatTime(point.getCapturedAtMillis()))
                    .append("</time></trkpt>\n");
        }
        return output.append("</trkseg></trk></gpx>").toString();
    }
    public BreadcrumbExportFormat getFormat() { return BreadcrumbExportFormat.GPX; }
    private String formatTime(long timestamp) {
        SimpleDateFormat format = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss'Z'");
        format.setTimeZone(TimeZone.getTimeZone("UTC"));
        return format.format(new Date(timestamp));
    }
    private String escape(String value) {
        return value.replace("&", "&amp;").replace("<", "&lt;").replace(">", "&gt;")
                .replace("\"", "&quot;").replace("'", "&apos;");
    }
}
