package io.github.testmaster7.legacysprint.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import io.github.testmaster7.legacysprint.LegacySprint;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(ClientPlayerEntity.class)
abstract class ClientPlayerEntityMixin {
    @ModifyExpressionValue(method = "tickMovement", at = @At(value = "INVOKE",
            target = "Lnet/minecraft/util/PlayerInput;sprint()Z"))
    private boolean legacySprint$readSprintInput(boolean sprintPressed) {
        MinecraftClient client = MinecraftClient.getInstance();
        return sprintPressed || (LegacySprint.isEnabled() && client.currentScreen == null);
    }
}
