package com.corrodinggames.rts.validator;

import java.io.File;

/**
 * Configuration options for standalone .rwmod / mod validation.
 */
public class ValidationOptions {
    private File coreAssetsDir;
    private File coreUnitsDir;
    private String gameVersion = "1.15";
    private boolean strictWorkshop = false;
    private boolean verbose = false;

    public File getCoreAssetsDir() {
        return coreAssetsDir;
    }

    public ValidationOptions setCoreAssetsDir(File coreAssetsDir) {
        this.coreAssetsDir = coreAssetsDir;
        return this;
    }

    public File getCoreUnitsDir() {
        return coreUnitsDir;
    }

    public ValidationOptions setCoreUnitsDir(File coreUnitsDir) {
        this.coreUnitsDir = coreUnitsDir;
        return this;
    }

    public String getGameVersion() {
        return gameVersion;
    }

    public ValidationOptions setGameVersion(String gameVersion) {
        if (gameVersion != null && !gameVersion.trim().isEmpty()) {
            this.gameVersion = gameVersion.trim();
        }
        return this;
    }

    public boolean isStrictWorkshop() {
        return strictWorkshop;
    }

    public ValidationOptions setStrictWorkshop(boolean strictWorkshop) {
        this.strictWorkshop = strictWorkshop;
        return this;
    }

    public boolean isVerbose() {
        return verbose;
    }

    public ValidationOptions setVerbose(boolean verbose) {
        this.verbose = verbose;
        return this;
    }
}
