package io.github.testmaster7.legacysprint;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.KeyMapping;
import net.minecraft.network.chat.Component;
import net.minecraft.ChatFormatting;
import net.minecraft.resources.ResourceLocation;
import com.mojang.blaze3d.platform.InputConstants;

public final class LegacySprint implements ClientModInitializer {
    private static final String MOD_ID = "legacy_sprint";
    private static final Component HUD_LABEL = Component.literal("Sprint Toggled").withStyle(ChatFormatting.ITALIC);
    private static KeyMapping toggle;
    private static boolean enabled = true;
    private static LocalPlayer lastPlayer;

    public static boolean isEnabled() {
        return enabled;
    }

    public static void onKeyPressed(long window, InputConstants.Key key) {
        Minecraft client = Minecraft.getInstance();
        if (window == client.getWindow().handle() && toggle != null && !toggle.isUnbound()
                && client.screen == null && client.player != null
                && key.equals(KeyBindingHelper.getBoundKeyOf(toggle))) {
            enabled = !enabled;
        }
    }

    @Override
    public void onInitializeClient() {
        toggle = KeyBindingHelper.registerKeyBinding(new KeyMapping(
                "key.legacy_sprint.toggle",
                InputConstants.Type.KEYSYM,
                InputConstants.KEY_I,
                KeyMapping.Category.register(ResourceLocation.fromNamespaceAndPath(MOD_ID, "controls"))
        ));

        ClientTickEvents.START_CLIENT_TICK.register(client -> {
            if (client.player != lastPlayer) {
                lastPlayer = client.player;
                enabled = true;
            }
        });

        HudElementRegistry.addLast(
                ResourceLocation.fromNamespaceAndPath(MOD_ID, "sprint_toggled"), (context, tickCounter) -> {
                    Minecraft client = Minecraft.getInstance();
                    if (enabled && client.player != null && !client.options.hideGui) {
                        context.drawString(client.font, HUD_LABEL, 5, 7, 0xFFAAAAAA);
                    }
                });
    }
}
