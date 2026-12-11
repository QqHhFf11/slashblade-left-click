package com.qhf.leftsb.mixin;

import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.MultiPlayerGameMode;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import static com.qhf.leftsb.SlashBladeCompat.isSlashBlade;

@Mixin(Minecraft.class)
public abstract class MixinMinecraft {

    @Redirect(
            method = "startUseItem",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/client/multiplayer/MultiPlayerGameMode;useItem(Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/world/InteractionHand;)Lnet/minecraft/world/InteractionResult;"
            )
    )
    private InteractionResult redirectUseItem(
            MultiPlayerGameMode gameMode,
            Player player,
            InteractionHand hand
    ) {
        if (isSlashBlade(player)) {
            return InteractionResult.PASS;
        }

        return gameMode.useItem(player, hand);
    }

    @Inject(method = "startAttack", at = @At("HEAD"), cancellable = true)
    public void startAttack(CallbackInfoReturnable<Boolean> cir){
        Minecraft mc = (Minecraft) (Object) this;
        LocalPlayer player = mc.player;
        if(mc.gameMode==null || player==null)return;
        if(isSlashBlade(player))
            cir.setReturnValue(false);
    }
}
