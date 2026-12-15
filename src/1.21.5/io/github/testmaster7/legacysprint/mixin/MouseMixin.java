package io.github.testmaster7.legacysprint.mixin;

import io.github.testmaster7.legacysprint.LegacySprint;
import net.minecraft.client.MouseHandler;
import com.mojang.blaze3d.platform.InputConstants;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(MouseHandler.class)
abstract class MouseMixin {
    @Inject(method = "onPress", at = @At("HEAD"))
    private void legacySprint$handlePress(long window, int button, int action, int mods, CallbackInfo ci) {
        if (action == InputConstants.PRESS) {
            LegacySprint.onKeyPressed(window, InputConstants.Type.MOUSE.getOrCreate(button));
        }
    }
}
