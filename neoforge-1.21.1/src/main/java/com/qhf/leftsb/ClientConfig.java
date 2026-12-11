package com.qhf.leftsb;

import net.neoforged.neoforge.common.ModConfigSpec;

public final class ClientConfig {
    public static final ModConfigSpec SPEC;
    public static final ModConfigSpec.BooleanValue ALLOW_OFFHAND_RIGHT_CLICK;

    static {
        ModConfigSpec.Builder builder = new ModConfigSpec.Builder();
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
