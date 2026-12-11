package com.qhf.leftsb;

import net.minecraftforge.common.ForgeConfigSpec;

public final class ClientConfig {
    public static final ForgeConfigSpec SPEC;
    public static final ForgeConfigSpec.BooleanValue ALLOW_OFFHAND_RIGHT_CLICK;

    static {
        ForgeConfigSpec.Builder builder = new ForgeConfigSpec.Builder();
        ALLOW_OFFHAND_RIGHT_CLICK = builder
                .comment("Allow offhand item use when the main hand holds a SlashBlade.")
                .translation("leftsb.configuration.allowOffhandRightClick")
                .define("allowOffhandRightClick", false);
        SPEC = builder.build();
    }

    private ClientConfig() {}

    public static boolean allowOffhandRightClick() {
        return SPEC.isLoaded() && ALLOW_OFFHAND_RIGHT_CLICK.get();
    }
}
