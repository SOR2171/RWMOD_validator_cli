package com.corrodinggames.rts.validator;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Structured validation report for a single .rwmod archive or mod folder.
 */
public class ValidationReport {
    public String targetPath;
    public String resolvedRootPath;
    public String packageType;
    public String modTitle;
    public String modDescription;
    public String minVersion;
    public String thumbnailPath;
    public String musicFolder;
    public boolean hasModInfo;
    public boolean coreUnitsLoaded;
    public int coreUnitCount;
    public int modUnitCount;
    public int mapCount;
    public int musicTrackCount;
    public long durationMs;

    private final List<String> errors = new ArrayList<String>();
    private final List<String> warnings = new ArrayList<String>();
    private final List<String> infoLogs = new ArrayList<String>();

    public void addError(String msg) {
        if (msg != null && !msg.trim().isEmpty() && !errors.contains(msg)) {
            errors.add(msg);
        }
    }

    public void addWarning(String msg) {
        if (msg != null && !msg.trim().isEmpty() && !warnings.contains(msg)) {
            warnings.add(msg);
        }
    }

    public void addInfo(String msg) {
        if (msg != null && !msg.trim().isEmpty()) {
            infoLogs.add(msg);
        }
    }

    public boolean isValid() {
        return errors.isEmpty();
    }

    public List<String> getErrors() {
        return Collections.unmodifiableList(errors);
    }

    public List<String> getWarnings() {
        return Collections.unmodifiableList(warnings);
    }

    public List<String> getInfoLogs() {
        return Collections.unmodifiableList(infoLogs);
    }

    public String toHumanString(boolean verbose) {
        StringBuilder sb = new StringBuilder();
        sb.append(isValid() ? "[PASS] " : "[FAIL] ");
        sb.append(targetPath);
        if (modTitle != null && !modTitle.isEmpty()) {
            sb.append(" (\"").append(modTitle).append("\")");
        }
        sb.append("\n");
        sb.append("  Package Type : ").append(packageType == null ? "UNKNOWN" : packageType).append("\n");
        sb.append("  mod-info.txt : ").append(hasModInfo ? "present" : "missing");
        if (minVersion != null) {
            sb.append(" (minVersion=").append(minVersion).append(")");
        }
        sb.append("\n");
        sb.append("  Units Loaded : ").append(modUnitCount)
          .append(" (maps=").append(mapCount)
          .append(", musicTracks=").append(musicTrackCount)
          .append(", coreUnits=").append(coreUnitsLoaded ? String.valueOf(coreUnitCount) : "none")
          .append(", time=").append(durationMs).append("ms)\n");

        if (!errors.isEmpty()) {
            sb.append("  Errors (").append(errors.size()).append("):\n");
            for (String err : errors) {
                sb.append("    - ").append(err.replace("\n", "\n      ")).append("\n");
            }
        }
        if (!warnings.isEmpty()) {
            sb.append("  Warnings (").append(warnings.size()).append("):\n");
            for (String warn : warnings) {
                sb.append("    - ").append(warn.replace("\n", "\n      ")).append("\n");
            }
        }
        if (verbose && !infoLogs.isEmpty()) {
            sb.append("  Logs (").append(infoLogs.size()).append("):\n");
            for (String log : infoLogs) {
                sb.append("    ").append(log).append("\n");
            }
        }
        return sb.toString();
    }

    public String toJson() {
        StringBuilder sb = new StringBuilder();
        sb.append("{\n");
        appendJsonField(sb, "valid", isValid(), true);
        appendJsonField(sb, "targetPath", targetPath, true);
        appendJsonField(sb, "resolvedRootPath", resolvedRootPath, true);
        appendJsonField(sb, "packageType", packageType, true);
        appendJsonField(sb, "modTitle", modTitle, true);
        appendJsonField(sb, "minVersion", minVersion, true);
        appendJsonField(sb, "hasModInfo", hasModInfo, true);
        appendJsonField(sb, "thumbnailPath", thumbnailPath, true);
        appendJsonField(sb, "musicFolder", musicFolder, true);
        appendJsonField(sb, "coreUnitsLoaded", coreUnitsLoaded, true);
        appendJsonField(sb, "coreUnitCount", coreUnitCount, true);
        appendJsonField(sb, "modUnitCount", modUnitCount, true);
        appendJsonField(sb, "mapCount", mapCount, true);
        appendJsonField(sb, "musicTrackCount", musicTrackCount, true);
        appendJsonField(sb, "durationMs", durationMs, true);
        appendJsonArray(sb, "errors", errors, true);
        appendJsonArray(sb, "warnings", warnings, false);
        sb.append("}");
        return sb.toString();
    }

    private static void appendJsonField(StringBuilder sb, String key, String val, boolean comma) {
        sb.append("  \"").append(escapeJson(key)).append("\": ");
        if (val == null) {
            sb.append("null");
        } else {
            sb.append("\"").append(escapeJson(val)).append("\"");
        }
        if (comma) sb.append(",");
        sb.append("\n");
    }

    private static void appendJsonField(StringBuilder sb, String key, boolean val, boolean comma) {
        sb.append("  \"").append(escapeJson(key)).append("\": ").append(val);
        if (comma) sb.append(",");
        sb.append("\n");
    }

    private static void appendJsonField(StringBuilder sb, String key, long val, boolean comma) {
        sb.append("  \"").append(escapeJson(key)).append("\": ").append(val);
        if (comma) sb.append(",");
        sb.append("\n");
    }

    private static void appendJsonArray(StringBuilder sb, String key, List<String> items, boolean comma) {
        sb.append("  \"").append(escapeJson(key)).append("\": [");
        if (!items.isEmpty()) {
            sb.append("\n");
            for (int i = 0; i < items.size(); i++) {
                sb.append("    \"").append(escapeJson(items.get(i))).append("\"");
                if (i + 1 < items.size()) sb.append(",");
                sb.append("\n");
            }
            sb.append("  ]");
        } else {
            sb.append("]");
        }
        if (comma) sb.append(",");
        sb.append("\n");
    }

    private static String escapeJson(String s) {
        if (s == null) return "";
        StringBuilder out = new StringBuilder(s.length() + 16);
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            switch (c) {
                case '\"': out.append("\\\""); break;
                case '\\': out.append("\\\\"); break;
                case '\b': out.append("\\b"); break;
                case '\f': out.append("\\f"); break;
                case '\n': out.append("\\n"); break;
                case '\r': out.append("\\r"); break;
                case '\t': out.append("\\t"); break;
                default:
                    if (c < 0x20) {
                        out.append(String.format("\\u%04x", (int) c));
                    } else {
                        out.append(c);
                    }
            }
        }
        return out.toString();
    }
}
