package com.indominrex.indosmod.hud;

import com.indominrex.indosmod.config.ModConfig;

public class HudOverlayManager {
    private final ModConfig config;

    public HudOverlayManager(ModConfig config) {
        this.config = config;
    }

    public float getHudScale() {
        return Math.max(0.5f, Math.min(2.0f, config.hudSizePercent / 100.0f));
    }

    public void setHudSizePercent(int percent) {
        config.hudSizePercent = Math.max(50, Math.min(200, percent));
    }

    public String getBrandPrefix() {
        return config.activeTheme.brandTitle + " v1.0";
    }
}
