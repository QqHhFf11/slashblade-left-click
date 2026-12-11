# Validation checklist — 1.1.0

## Source inspection

Both versions' mapped Minecraft/loader source confirms that `Minecraft.startUseItem()` iterates main hand before offhand. Entity and block interaction precede item use; a consuming result or block FAIL may terminate the loop. Offhand `useItemOn` with a nonempty stack is now gated before prediction and the interaction packet, as is offhand `useItem`. Main-hand block activation and entity calls are not intercepted. If a modded block requires the offhand held item to activate it, that interaction cannot be separated from item use by this client-only packet gate.

The original left-click handlers still perform the same main-hand use/release and same conditional `keyUse.setDown` writes. Those writes are tagged as synthetic; a passive KeyMapping observer tracks genuine logical use-binding writes separately. The original queued-click invocation inside `handleKeybinds` is distinguished from the held repeat, allowing quick genuine taps while denying synthetic-only repeats. The recorded permission is reset on focus loss. For active offhand use with a main-hand SlashBlade, the vanilla release condition also requires genuine use held down; its release packet path is unchanged. No physical-key polling is used. The original left-click release callback may still interrupt an active offhand use while pressing/releasing both buttons; its behavior has not been modified.

Forge's original common mod constructor registers a listener using the client input API. This may fail on a dedicated server, independently of the new setting. NeoForge separates client registration from its empty common entry point. Both versions' Mixin config lists the Minecraft Mixin under `client`. No dedicated server boot has been verified. The addon is intended to be installed only on the client.

## Live test matrix

All items below require an actual runtime with matching SlashBlade and are **not yet tested** on either version.

| Test | Forge 1.20.1 | NeoForge 1.21.1 |
| --- | --- | --- |
| Off: offhand use and block placement blocked | Pending | Pending |
| On: shield blocks and releases normally | Pending | Pending |
| On: torch places normally on a suitable surface | Pending | Pending |
| On: food can be eaten (survival, hungry) | Pending | Pending |
| On: bow can draw and shoot (with arrows) | Pending | Pending |
| Chest interaction takes priority | Pending | Pending |
| Ordinary main-hand item controls unaffected | Pending | Pending |
| Original left-click SlashBlade controls still work | Pending | Pending |
| Both settings: holding attack alone does not initiate offhand use or place blocks | Pending | Pending |
| Both settings: focus loss and re-entry do not permit synthetic offhand use | Pending | Pending |
| Both settings: workbench, furnace and villager interaction preserved | Pending | Pending |
| Simultaneous left/right press, release, rapid tap and rebound keys | Pending | Pending |
| Disable, save, restart; default and changed config persist | Pending | Pending |
| Join a SlashBlade server without the addon installed | Pending | Pending |
| Dedicated server with addon installed (diagnostic only) | Pending | Pending |

Local wrapper build attempts on both projects stopped at the Gradle distribution download with network unreachable, before compilation. CI is the next build validation path. Do not publish a stable binary until both builds and in-game checks succeed.
