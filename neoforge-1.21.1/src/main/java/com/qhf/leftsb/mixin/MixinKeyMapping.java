package com.qhf.leftsb.mixin;

import com.qhf.leftsb.SyntheticUseState;
import net.minecraft.client.KeyMapping;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(KeyMapping.class)
public abstract class MixinKeyMapping {
    @Inject(method = "setDown", at = @At("HEAD"))
    private void leftsb$observeUseKeyWrite(boolean down, CallbackInfo ci) {
        SyntheticUseState.observeSetDown((KeyMapping) (Object) this, down);
    }
}
