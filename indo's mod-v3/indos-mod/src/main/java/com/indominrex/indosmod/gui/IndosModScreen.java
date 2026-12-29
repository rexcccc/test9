package com.indominrex.indosmod.gui;

import com.indominrex.indosmod.IndosModClient;
import com.indominrex.indosmod.theme.ModTheme;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.text.Text;

public class IndosModScreen extends Screen {
    public IndosModScreen() {
        super(Text.literal("Indo's Mod"));
    }

    @Override
    protected void init() {
        int centerX = this.width / 2;
        int centerY = this.height / 2;

        this.addDrawableChild(ButtonWidget.builder(
            Text.literal("Theme: " + IndosModClient.CONFIG.activeTheme.brandTitle),
            button -> {
                IndosModClient.CONFIG.activeTheme = IndosModClient.CONFIG.activeTheme.next();
                button.setMessage(Text.literal("Theme: " + IndosModClient.CONFIG.activeTheme.brandTitle));
            }
        ).dimensions(centerX - 100, centerY - 10, 200, 20).build());

        this.addDrawableChild(ButtonWidget.builder(
            Text.literal("HUD Size: " + IndosModClient.CONFIG.hudSizePercent + "%"),
            button -> {
                int nextSize = IndosModClient.CONFIG.hudSizePercent + 10;
                if (nextSize > 150) nextSize = 60;
                IndosModClient.HUD.setHudSizePercent(nextSize);
                button.setMessage(Text.literal("HUD Size: " + IndosModClient.CONFIG.hudSizePercent + "%"));
            }
        ).dimensions(centerX - 100, centerY + 18, 200, 20).build());

        this.addDrawableChild(ButtonWidget.builder(
            Text.literal("Close"),
            button -> this.close()
        ).dimensions(centerX - 100, centerY + 46, 200, 20).build());
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        ModTheme theme = IndosModClient.CONFIG.activeTheme;
        int panelWidth = 240;
        int panelHeight = 130;
        int left = (this.width - panelWidth) / 2;
        int top = (this.height - panelHeight) / 2 - 10;

        this.renderBackground(context, mouseX, mouseY, delta);
        context.fill(left, top, left + panelWidth, top + panelHeight, theme.backgroundColor);
        context.drawBorder(left, top, panelWidth, panelHeight, theme.borderColor);

        context.drawCenteredTextWithShadow(
            this.textRenderer,
            Text.literal(theme.brandTitle + " // indominrex"),
            this.width / 2,
            top + 14,
            theme.textColor
        );

        super.render(context, mouseX, mouseY, delta);
    }

    @Override
    public boolean shouldPause() {
        return false;
    }
}
