package com.qhf.leftsb.mixin;

import com.mojang.blaze3d.platform.InputConstants;
import com.qhf.leftsb.ClientConfig;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.MultiPlayerGameMode;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import org.lwjgl.glfw.GLFW;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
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
        if (isSlashBlade(player)
                && (hand == InteractionHand.MAIN_HAND
                || !ClientConfig.allowOffhandRightClick()
                || leftsb$isSyntheticUse())) {
            return InteractionResult.PASS;
        }

        return gameMode.useItem(player, hand);
    }

    // The original left-click handlers set keyUse down to sustain SlashBlade attacks.
    // Do not let that synthetic hold initiate offhand item use.
    @Unique
    private boolean leftsb$isSyntheticUse() {
        Minecraft mc = (Minecraft) (Object) this;
        if (!mc.options.keyAttack.isDown()) {
            return false;
        }
        InputConstants.Key key = mc.options.keyUse.getKey();
        long window = mc.getWindow().getWindow();
        if (key.getType() == InputConstants.Type.MOUSE) {
            return GLFW.glfwGetMouseButton(window, key.getValue()) != GLFW.GLFW_PRESS;
        }
        if (key.getType() == InputConstants.Type.KEYSYM) {
            return key.getValue() < 0 || !InputConstants.isKeyDown(window, key.getValue());
        }
        return true;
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
