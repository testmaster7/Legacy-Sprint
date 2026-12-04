package io.github.testmaster7.legacysprint;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.hud.VanillaHudElements;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;
import net.minecraft.util.Identifier;
import org.lwjgl.glfw.GLFW;

public final class LegacySprint implements ClientModInitializer {
    private static final String MOD_ID = "legacy_sprint";
    private static final Text HUD_LABEL = Text.literal("Sprint Toggled").formatted(Formatting.ITALIC);
    private static boolean enabled;

    public static boolean isEnabled() {
        return enabled;
    }

    @Override
    public void onInitializeClient() {
        KeyBinding toggle = KeyBindingHelper.registerKeyBinding(new KeyBinding(
                "key.legacy_sprint.toggle",
                InputUtil.Type.KEYSYM,
                GLFW.GLFW_KEY_LEFT_ALT,
                KeyBinding.Category.create(Identifier.of(MOD_ID, "controls"))
        ));

        ClientTickEvents.START_CLIENT_TICK.register(client -> {
            while (toggle.wasPressed()) {
                if (client.currentScreen == null && client.player != null) {
                    enabled = !enabled;
                }
            }
        });

        HudElementRegistry.attachElementBefore(VanillaHudElements.CHAT,
                Identifier.of(MOD_ID, "sprint_toggled"), (context, tickCounter) -> {
                    MinecraftClient client = MinecraftClient.getInstance();
                    if (enabled && client.player != null && !client.options.hudHidden
                            && !client.getDebugHud().shouldShowDebugHud()) {
                        context.drawTextWithShadow(client.textRenderer, HUD_LABEL, 5, 7, 0xFFAAAAAA);
                    }
                });
    }
}
