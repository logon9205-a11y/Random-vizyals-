package com.randomvisls;

import com.randomvisls.config.ModConfig;
import com.randomvisls.emotes.EmoteManager;
import com.randomvisls.gui.ClickGuiScreen;
import com.randomvisls.gui.EmoteWheelScreen;
import com.randomvisls.hud.HudRenderer;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import org.lwjgl.glfw.GLFW;

public class RandomVislsMod implements ClientModInitializer {
    public static final String MOD_ID = "randomvisls";

    public static KeyBinding keyMenu;
    public static KeyBinding keyEmoteWheel;
    public static KeyBinding keyZoom;
    public static KeyBinding keyFreelook;

    public static boolean isZooming = false;
    public static boolean isFreelooking = false;
    public static float freelookYaw = 0f;
    public static float freelookPitch = 0f;

    @Override
    public void onInitializeClient() {
        ModConfig.load();

        keyMenu = KeyBindingHelper.registerKeyBinding(new KeyBinding(
                "key.randomvisls.menu",
                InputUtil.Type.KEYSYM,
                GLFW.GLFW_KEY_RIGHT_SHIFT,
                "category.randomvisls"
        ));

        keyEmoteWheel = KeyBindingHelper.registerKeyBinding(new KeyBinding(
                "key.randomvisls.emotes",
                InputUtil.Type.KEYSYM,
                GLFW.GLFW_KEY_B,
                "category.randomvisls"
        ));

        keyZoom = KeyBindingHelper.registerKeyBinding(new KeyBinding(
                "key.randomvisls.zoom",
                InputUtil.Type.KEYSYM,
                GLFW.GLFW_KEY_C,
                "category.randomvisls"
        ));

        keyFreelook = KeyBindingHelper.registerKeyBinding(new KeyBinding(
                "key.randomvisls.freelook",
                InputUtil.Type.KEYSYM,
                GLFW.GLFW_KEY_LEFT_ALT,
                "category.randomvisls"
        ));

        HudRenderCallback.EVENT.register(new HudRenderer());

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            if (client == null || client.player == null) {
                isZooming = false;
                isFreelooking = false;
                return;
            }

            while (keyMenu.wasPressed()) {
                if (client.currentScreen == null) {
                    client.setScreen(new ClickGuiScreen());
                }
            }

            while (keyEmoteWheel.wasPressed()) {
                if (client.currentScreen == null) {
                    client.setScreen(new EmoteWheelScreen());
                }
            }

            isZooming = ModConfig.zoomEnabled && keyZoom.isPressed();

            if (ModConfig.freelookEnabled && keyFreelook.isPressed()) {
                if (!isFreelooking) {
                    isFreelooking = true;
                    freelookYaw = client.player.getYaw();
                    freelookPitch = client.player.getPitch();
                }
            } else {
                isFreelooking = false;
            }

            EmoteManager.tick();
        });
    }
}
