package com.indominrex.indosmod.theme;

public enum ModTheme {
    MONOCHROME("MONOMOD", 0xCC0A0A0A, 0xCC1A1A1A, 0xFFFFFFFF, 0xFFF0F0F0),
    STARMOD("STARMOD", 0xCC030308, 0xCC0D0D14, 0xFFD9D9E3, 0xFFFFFFFF),
    TIKOMOD("TIKOMOD", 0xCC041224, 0xCC0A2647, 0xFF48CAE4, 0xFFCAF0F8);

    public final String brandTitle;
    public final int backgroundColor;
    public final int subPanelColor;
    public final int borderColor;
    public final int textColor;

    ModTheme(String brandTitle, int backgroundColor, int subPanelColor, int borderColor, int textColor) {
        this.brandTitle = brandTitle;
        this.backgroundColor = backgroundColor;
        this.subPanelColor = subPanelColor;
        this.borderColor = borderColor;
        this.textColor = textColor;
    }

    public ModTheme next() {
        ModTheme[] values = values();
        return values[(this.ordinal() + 1) % values.length];
    }
}
