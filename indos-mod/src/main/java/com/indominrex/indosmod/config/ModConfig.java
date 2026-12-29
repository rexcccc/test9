package com.indominrex.indosmod.config;

import com.indominrex.indosmod.theme.ModTheme;

public class ModConfig {
    public ModTheme activeTheme = ModTheme.TIKOMOD;

    // General & Display Settings
    public boolean soundEffects = true;
    public boolean chatColors = false;
    public boolean trackSellsAndBuys = true;
    public boolean saveDataOnExit = true;
    public int hudSizePercent = 80;
    public int popupOpacityPercent = 30;
    public int guiOpacityPercent = 0;
    public String profitHudDisplay = "GRAPH_ONLY"; // BOTH, GRAPH_ONLY, MONEY_ONLY

    // HUD Overlays
    public boolean profitHudEnabled = true;
    public boolean compactBarEnabled = false;
    public boolean taxHudEnabled = false;
    public boolean giveawayHudEnabled = false;
    public boolean balanceHudEnabled = true;
    public boolean crosshairEnabled = true;
    public boolean snapToGrid = true;

    // Payment Cutscene Rules (outgoing strictly disabled)
    public boolean bigPaymentCutscenes = true;
    public boolean popupAnimations = true;
    public boolean showPayerNameOnCutscene = true;
    public boolean streamOverlayMode = false;
    public final boolean showOutgoingPaymentCutscenes = false; // Permanently disabled
}
