package com.corrodinggames.rts.gameFramework;

public class SettingsEngine {
    public int storageType = 0;
    public int modSettingsVersion = 1;
    public String modSettings = "";
    public int lastModCount = 0;
    public boolean loadDisabledModData = true;
    public boolean disableModLazyLoad = false;
    public boolean disableDigitGrouping = false;
    public boolean teamShaders = false;
    public boolean liveReloading = false;
    public boolean renderExtraShadows = true;

    public boolean save() {
        return true;
    }
}
