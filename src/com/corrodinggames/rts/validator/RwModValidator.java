package com.corrodinggames.rts.validator;

import com.corrodinggames.rts.game.units.custom.ag;
import com.corrodinggames.rts.game.units.custom.l;
import com.corrodinggames.rts.gameFramework.e.c;
import com.corrodinggames.rts.gameFramework.i.b;
import com.corrodinggames.rts.gameFramework.utility.ab;
import com.corrodinggames.rts.gameFramework.utility.ae;
import com.corrodinggames.rts.gameFramework.utility.j;
import java.io.File;
import java.io.IOException;
import java.util.Collections;
import java.util.Locale;
import java.util.zip.ZipFile;

/**
 * Standalone pure-JDK validator backed by Rusted Warfare's extracted mod loader
 * and INI specification engine.
 */
public class RwModValidator {

    public static synchronized ValidationReport validate(File target, ValidationOptions options) {
        if (options == null) {
            options = new ValidationOptions();
        }
        long startNs = System.nanoTime();
        ValidationReport report = new ValidationReport();
        report.targetPath = target != null ? target.getPath() : "<null>";

        if (target == null) {
            report.addError("Target mod path is null.");
            report.durationMs = elapsedMs(startNs);
            return report;
        }

        File absTarget = target.getAbsoluteFile();
        report.targetPath = absTarget.getPath();
        if (!absTarget.exists()) {
            report.addError("Target path does not exist: " + absTarget.getPath());
            report.durationMs = elapsedMs(startNs);
            return report;
        }

        String lowerName = absTarget.getName().toLowerCase(Locale.ROOT);
        if (absTarget.isDirectory()) {
            report.packageType = "DIRECTORY";
            if (lowerName.endsWith(".rwmod") || lowerName.endsWith(".zip")) {
                report.addError("Directory name ends with .rwmod/.zip: '" + absTarget.getName()
                    + "'. Archive mods must be Zip files, and extracted folders must not end with .rwmod/.zip.");
                report.durationMs = elapsedMs(startNs);
                return report;
            }
        } else if (absTarget.isFile()) {
            if (lowerName.endsWith(".rwmod")) {
                report.packageType = "RWMOD_ARCHIVE";
            } else if (lowerName.endsWith(".zip")) {
                report.packageType = "ZIP_ARCHIVE";
                report.addWarning("Archive uses '.zip' extension; Rusted Warfare requires '.rwmod' for archive distribution.");
            } else {
                report.packageType = "UNKNOWN_FILE";
                report.addError("Unsupported mod file extension: '" + absTarget.getName()
                    + "' (expected .rwmod archive or mod folder).");
                report.durationMs = elapsedMs(startNs);
                return report;
            }
            if (!checkZipReadable(absTarget, report)) {
                report.durationMs = elapsedMs(startNs);
                return report;
            }
        } else {
            report.packageType = "OTHER";
            report.addError("Target is neither a regular file nor a directory: " + absTarget.getPath());
            report.durationMs = elapsedMs(startNs);
            return report;
        }

        if (options.getCoreAssetsDir() != null && !options.getCoreAssetsDir().isDirectory()) {
            report.addError("Configured --core-assets directory does not exist: " + options.getCoreAssetsDir().getPath());
            report.durationMs = elapsedMs(startNs);
            return report;
        }
        if (options.getCoreUnitsDir() != null && !options.getCoreUnitsDir().isDirectory()) {
            report.addError("Configured --core-units directory does not exist: " + options.getCoreUnitsDir().getPath());
            report.durationMs = elapsedMs(startNs);
            return report;
        }

        try {
            runEngineValidation(absTarget, options, report);
        } catch (Throwable t) {
            report.addError("Unexpected validator failure: " + t.getClass().getSimpleName() + ": " + t.getMessage());
        } finally {
            try {
                ae.b();
                ag.clearCachesForValidation();
            } catch (Throwable ignored) {
            }
        }

        report.durationMs = elapsedMs(startNs);
        return report;
    }

    private static boolean checkZipReadable(File archiveFile, ValidationReport report) {
        try (ZipFile zf = new ZipFile(archiveFile)) {
            if (zf.size() == 0) {
                report.addError("Archive is empty (0 zip entries): " + archiveFile.getName());
                return false;
            }
            return true;
        } catch (IOException e) {
            report.addError("Corrupt or invalid .rwmod/.zip archive '" + archiveFile.getName() + "': " + e.getMessage());
            return false;
        }
    }

    private static void runEngineValidation(File absTarget, ValidationOptions options, ValidationReport report) {
        ae.b();
        ag.clearCachesForValidation();

        c.coreAssetsDir = options.getCoreAssetsDir();
        c.coreUnitsDir = options.getCoreUnitsDir();
        c.baseModsDir = absTarget.isDirectory() ? absTarget : absTarget.getParentFile();

        com.corrodinggames.rts.gameFramework.l gw =
            com.corrodinggames.rts.gameFramework.l.resetHeadless(options.getGameVersion(), options.isVerbose());
        gw.bZ.standaloneModTargets = Collections.singletonList(absTarget);

        try {
            ag.h();
        } catch (RuntimeException e) {
            report.addError(e.getMessage() != null ? e.getMessage() : e.toString());
        }

        b mod = gw.bZ.getAllMods().isEmpty() ? null : gw.bZ.getAllMods().get(0);
        if (mod == null) {
            report.addError("Failed to register mod target in ModManager.");
            return;
        }

        report.resolvedRootPath = mod.q;
        report.modTitle = mod.a();
        report.modDescription = mod.u;
        report.minVersion = mod.v;
        report.musicFolder = mod.M;
        report.mapCount = mod.F;
        report.musicTrackCount = mod.q().size();

        if (mod.R != null) {
            report.addError(mod.R);
        }
        for (String err : mod.V) {
            report.addError(err);
        }
        if (mod.S != null) {
            report.addError(mod.S);
        }
        for (String warn : mod.U) {
            if (isFatalModInfoOrMusicMessage(warn)) {
                report.addError(warn);
            } else {
                report.addWarning(warn);
            }
        }

        ab modInfoIni = mod.o();
        report.hasModInfo = (modInfoIni != null);
        if (modInfoIni == null) {
            boolean alreadyReportedNested = false;
            for (String err : report.getErrors()) {
                if (err.contains("mod-info.txt") || err.contains("No mod info")) {
                    alreadyReportedNested = true;
                    break;
                }
            }
            if (!alreadyReportedNested) {
                if (options.isStrictWorkshop()) {
                    report.addError("Missing mod-info.txt at root of mod (required by --strict-workshop).");
                } else {
                    report.addWarning("Missing mod-info.txt at root of mod (required for Steam Workshop and minVersion metadata).");
                }
            }
        } else {
            String explicitTitle = modInfoIni.b("mod", "title", (String) null);
            if (explicitTitle != null && !explicitTitle.trim().isEmpty()) {
                report.modTitle = explicitTitle.trim();
            } else if (options.isStrictWorkshop()) {
                report.addError("Missing required [mod]title in mod-info.txt (--strict-workshop).");
            } else {
                report.addWarning("Missing [mod]title in mod-info.txt (recommended for identification).");
            }

            String thumb = modInfoIni.b("mod", "thumbnail", (String) null);
            if (thumb != null && !thumb.trim().isEmpty()) {
                thumb = thumb.trim();
                report.thumbnailPath = thumb;
                validateThumbnail(gw, mod, thumb, report);
            } else if (options.isStrictWorkshop()) {
                report.addWarning("Missing [mod]thumbnail in mod-info.txt (recommended for Steam Workshop).");
            }
        }

        int coreCount = 0;
        int modCount = 0;
        for (l unitMeta : l.d) {
            if (unitMeta.J == null) {
                coreCount++;
            } else if (unitMeta.J == mod) {
                modCount++;
                for (String unitWarn : unitMeta.gt) {
                    report.addWarning("[" + unitMeta.M + "] " + unitWarn);
                }
            }
        }
        report.coreUnitCount = coreCount;
        report.coreUnitsLoaded = coreCount > 0;
        report.modUnitCount = modCount;

        for (String err : com.corrodinggames.rts.gameFramework.l.capturedErrors) {
            report.addError(err);
        }
        for (String warn : com.corrodinggames.rts.gameFramework.l.capturedWarnings) {
            report.addWarning(warn);
        }
        for (String log : com.corrodinggames.rts.gameFramework.l.capturedLogs) {
            report.addInfo(log);
        }

        if (report.isValid() && modCount == 0 && report.mapCount == 0 && report.musicTrackCount == 0) {
            report.addWarning("Mod loaded with 0 units (.ini), 0 maps (.tmx), and 0 music tracks (.ogg). Check directory layout.");
        }
    }

    private static void validateThumbnail(
            com.corrodinggames.rts.gameFramework.l gw,
            b mod,
            String thumbRelative,
            ValidationReport report) {
        if (thumbRelative.contains("..")) {
            report.addError("[mod]thumbnail cannot contain '..': " + thumbRelative);
            return;
        }
        String fullPath = ag.a(mod.q, thumbRelative);
        j stream = com.corrodinggames.rts.gameFramework.e.a.k(fullPath);
        if (stream == null) {
            report.addError("[mod]thumbnail file not found: " + thumbRelative);
            return;
        }
        try {
            gw.bO.a(stream, false);
        } catch (RuntimeException e) {
            report.addError("[mod]thumbnail image is invalid/corrupt (" + thumbRelative + "): " + e.getMessage());
        } finally {
            try {
                stream.close();
            } catch (IOException ignored) {
            }
        }
    }

    private static boolean isFatalModInfoOrMusicMessage(String msg) {
        if (msg == null) return false;
        return msg.contains("Could not read target music folder")
            || msg.contains("Could not find any .ogg files")
            || msg.contains("Error loading mod-info.txt");
    }

    private static long elapsedMs(long startNs) {
        return (System.nanoTime() - startNs) / 1_000_000L;
    }
}
