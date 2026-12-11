package com.qhf.leftsb.mixin;

import com.qhf.leftsb.ClientConfig;
import com.qhf.leftsb.SyntheticUseState;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.MultiPlayerGameMode;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.BlockHitResult;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.Slice;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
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
        if (isSlashBlade(player)
                && (hand == InteractionHand.MAIN_HAND
                || !leftsb$allowsOffhand())) {
            return InteractionResult.PASS;
        }

        return gameMode.useItem(player, hand);
    }

    // Block before useItemOn performs prediction or sends the interaction packet.
    // Leave main-hand block activation and all entity interactions untouched.
    @Redirect(
            method = "startUseItem",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/client/multiplayer/MultiPlayerGameMode;useItemOn(Lnet/minecraft/client/player/LocalPlayer;Lnet/minecraft/world/InteractionHand;Lnet/minecraft/world/phys/BlockHitResult;)Lnet/minecraft/world/InteractionResult;"
            )
    )
    private InteractionResult leftsb$redirectUseItemOn(
            MultiPlayerGameMode gameMode, LocalPlayer player,
            InteractionHand hand, BlockHitResult hitResult
    ) {
        if (hand == InteractionHand.OFF_HAND
                && isSlashBlade(player)
                && !player.getOffhandItem().isEmpty()
                && !leftsb$allowsOffhand()) {
            return InteractionResult.PASS;
        }
        return gameMode.useItemOn(player, hand, hitResult);
    }

    // While using an offhand item, only a genuine use hold may sustain it.
    // Keep vanilla's releaseUsingItem call and its network behaviour unchanged.
    @Redirect(method = "handleKeybinds",
            slice = @Slice(
                    from = @At(value = "FIELD",
                            target = "Lnet/minecraft/client/Options;keyUse:Lnet/minecraft/client/KeyMapping;", ordinal = 0),
                    to = @At(value = "INVOKE",
                            target = "Lnet/minecraft/client/multiplayer/MultiPlayerGameMode;releaseUsingItem(Lnet/minecraft/world/entity/player/Player;)V")
            ),
            at = @At(value = "INVOKE", target = "Lnet/minecraft/client/KeyMapping;isDown()Z"))
    private boolean leftsb$keepUsingItem(KeyMapping mapping) {
        Minecraft mc = (Minecraft) (Object) this;
        if (mapping == mc.options.keyUse && mc.player != null
                && mc.player.getUsedItemHand() == InteractionHand.OFF_HAND
                && isSlashBlade(mc.player)) {
            return mapping.isDown() && ClientConfig.allowOffhandRightClick()
                    && mc.isWindowActive() && SyntheticUseState.permitsOffhand(false);
        }
        return mapping.isDown();
    }

    @Unique
    private boolean leftsb$queuedUseClick;

    // The first call is inside the vanilla consumeClick loop. The second
    // call is the held-key repeat, which may be driven by our synthetic hold.
    @Inject(method = "handleKeybinds", at = @At(value = "INVOKE",
            target = "Lnet/minecraft/client/Minecraft;startUseItem()V", ordinal = 0))
    private void leftsb$beforeQueuedUse(CallbackInfo ci) {
        leftsb$queuedUseClick = true;
    }

    @Inject(method = "handleKeybinds", at = @At(value = "INVOKE",
            target = "Lnet/minecraft/client/Minecraft;startUseItem()V", ordinal = 0,
            shift = At.Shift.AFTER))
    private void leftsb$afterQueuedUse(CallbackInfo ci) {
        leftsb$queuedUseClick = false;
    }

    @Inject(method = "setWindowActive", at = @At("HEAD"))
    private void leftsb$onWindowFocus(boolean focused, CallbackInfo ci) {
        if (!focused) {
            SyntheticUseState.reset();
            leftsb$queuedUseClick = false;
        }
    }

    @Unique
    private boolean leftsb$allowsOffhand() {
        Minecraft mc = (Minecraft) (Object) this;
        return ClientConfig.allowOffhandRightClick()
                && mc.isWindowActive()
                && SyntheticUseState.permitsOffhand(leftsb$queuedUseClick);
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
