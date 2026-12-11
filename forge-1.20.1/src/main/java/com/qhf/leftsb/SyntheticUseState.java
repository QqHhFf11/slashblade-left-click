package com.qhf.leftsb;

import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;

/**
 * Tracks the provenance of the Use Item binding without polling physical keys.
 * All writes occur on the Minecraft client thread.
 */
public final class SyntheticUseState {
    private static boolean syntheticWrite;
    private static boolean realUseDown;
    private static boolean realPressSinceFocus;

    private SyntheticUseState() {}

    /** Preserve the original setDown call, but identify it as our synthetic write. */
    public static void setDown(KeyMapping mapping, boolean down) {
        boolean previous = syntheticWrite;
        syntheticWrite = true;
        try {
            mapping.setDown(down);
        } finally {
            syntheticWrite = previous;
        }
    }

    /** Observe actual logical use-binding writes; synthetic ones cannot create real input. */
    public static void observeSetDown(KeyMapping mapping, boolean down) {
        if (syntheticWrite) return;
        Minecraft mc = Minecraft.getInstance();
        if (mc == null || mc.options == null || mapping != mc.options.keyUse) return;
        if (!mc.isWindowActive()) {
            reset();
            return;
        }
        realUseDown = down;
        if (down) realPressSinceFocus = true;
    }

    public static void reset() {
        realUseDown = false;
        realPressSinceFocus = false;
    }

    /**
     * Queued clicks survive a quick press/release before the tick; held repeats
     * require a genuine still-down binding. A lost-focus synthetic hold can
     * never become real input just because the attack binding was released.
     */
    public static boolean permitsOffhand(boolean queuedClick) {
        return queuedClick ? realPressSinceFocus : realUseDown;
    }
}
