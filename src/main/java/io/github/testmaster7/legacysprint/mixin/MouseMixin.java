package io.github.testmaster7.legacysprint.mixin;

import io.github.testmaster7.legacysprint.LegacySprint;
import net.minecraft.client.MouseHandler;
import net.minecraft.client.input.MouseButtonInfo;
import com.mojang.blaze3d.platform.InputConstants;
import com.mojang.blaze3d.platform.InputConstants;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(MouseHandler.class)
abstract class MouseMixin {
    @Inject(method = "onButton", at = @At("HEAD"))
    private void legacySprint$handlePress(long window, MouseButtonInfo input, int action, CallbackInfo ci) {
        if (action == InputConstants.PRESS) {
            LegacySprint.onKeyPressed(window, InputConstants.Type.MOUSE.getOrCreate(input.button()));
        }
    }
}
