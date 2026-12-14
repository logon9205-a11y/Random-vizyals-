package com.randomvisls.mixin;

import com.randomvisls.emotes.EmoteManager;
import com.randomvisls.emotes.EmoteManager.EmoteType;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.client.render.entity.PlayerEntityRenderer;
import net.minecraft.client.render.entity.state.PlayerEntityRenderState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(PlayerEntityRenderer.class)
public class PlayerEntityRendererMixin {

    @Inject(method = "updateRenderState(Lnet/minecraft/client/network/AbstractClientPlayerEntity;Lnet/minecraft/client/render/entity/state/PlayerEntityRenderState;F)V", at = @At("TAIL"), require = 0)
    private void onUpdateRenderState(AbstractClientPlayerEntity player, PlayerEntityRenderState state, float tickDelta, CallbackInfo ci) {
        MinecraftClient client = MinecraftClient.getInstance();
        if (client == null || client.player == null || player != client.player) return;
        if (!EmoteManager.isPlaying()) return;

        EmoteType emote = EmoteManager.getCurrentEmote();
        float time = (player.age + tickDelta) * 0.4f;

        switch (emote) {
            case WAVE -> {
                state.handSwinging = true;
                state.handSwingProgress = (float) ((Math.sin(time * 1.5f) + 1.0) * 0.4);
            }
            case SMILE -> {
                state.sneaking = false;
                state.handSwinging = true;
                state.handSwingProgress = 0.25f;
            }
            case DANCE -> {
                state.sneaking = Math.sin(time * 2.0f) > 0;
                state.handSwinging = true;
                state.handSwingProgress = (float) ((Math.cos(time * 2.0f) + 1.0) * 0.5);
            }
            case DAB -> {
                state.sneaking = true;
                state.handSwinging = true;
                state.handSwingProgress = 0.7f;
            }
            case SALUTE -> {
                state.handSwinging = true;
                state.handSwingProgress = 0.85f;
            }
            default -> {}
        }
    }
}
