package com.indominrex.indosmod;

import com.indominrex.indosmod.alerts.PaymentAlertManager;
import com.indominrex.indosmod.config.ModConfig;
import com.indominrex.indosmod.gui.IndosModScreen;
import com.indominrex.indosmod.hud.HudOverlayManager;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import org.lwjgl.glfw.GLFW;

public class IndosModClient implements ClientModInitializer {
    public static final String MOD_ID = "indos_mod";
    public static final ModConfig CONFIG = new ModConfig();
    public static final PaymentAlertManager ALERTS = new PaymentAlertManager(CONFIG);
    public static final HudOverlayManager HUD = new HudOverlayManager(CONFIG);

    private static KeyBinding openMenuKey;

    @Override
    public void onInitializeClient() {
        openMenuKey = KeyBindingHelper.registerKeyBinding(new KeyBinding(
            "key.indos_mod.open_menu",
            InputUtil.Type.KEYSYM,
            GLFW.GLFW_KEY_RIGHT_SHIFT,
            "category.indos_mod.keys"
        ));

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            if (client.player == null) {
                return;
            }
            while (openMenuKey.wasPressed()) {
                client.setScreen(new IndosModScreen());
            }
        });

        System.out.println("Initialized Indo's Mod (" + CONFIG.activeTheme.brandTitle + ") // indominrex");
    }
}
