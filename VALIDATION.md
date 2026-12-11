# Validation checklist — 1.1.0

## Source inspection

The supplied original archives contain the mapped Minecraft/loader sources in generated build caches. Both versions' `Minecraft.startUseItem()` iterate main hand before offhand. The loader interaction event and entity/block interaction precede item use. A consuming result or a block FAIL can terminate the loop. No `useItemOn` interception was added, so chest and torch interaction follows the same rules as 1.0.0.

Original left-click handlers directly call main-hand use and may set `keyUse` down. The changed redirect checks the actual bound mouse or keyboard use key when the attack key is held, so a synthetic held use alone cannot enable offhand `useItem`. The original behavior of `useItemOn` and the original left-click release handler are unchanged. Rapid simultaneous taps, scan-code-only bindings with attack held (conservatively blocked) and interference from other input mods need verification. In particular, the original attack-release callback calls `releaseUsingItem`; simultaneous left/right use may release the active offhand use. Test separately without changing that original callback.

Forge's original common mod constructor registers a listener using the client input API. This may fail on a dedicated server, independently of the new setting. NeoForge separates client registration from its empty common entry point. Both versions' Mixin config lists the Minecraft Mixin under `client`. No dedicated server boot has been verified. The addon is intended to be installed only on the client.

## Live test matrix

All items below require an actual runtime with matching SlashBlade and are **not yet tested** on either version.

| Test | Forge 1.20.1 | NeoForge 1.21.1 |
| --- | --- | --- |
| Default off, SlashBlade in main hand: old item-use behavior | Pending | Pending |
| On: shield blocks and releases normally | Pending | Pending |
| On: torch places normally on a suitable surface | Pending | Pending |
| On: food can be eaten (survival, hungry) | Pending | Pending |
| On: bow can draw and shoot (with arrows) | Pending | Pending |
| Chest interaction takes priority | Pending | Pending |
| Ordinary main-hand item controls unaffected | Pending | Pending |
| Original left-click SlashBlade controls still work | Pending | Pending |
| On: holding attack alone does not initiate offhand item use | Pending | Pending |
| Simultaneous left/right press, release, rapid tap and rebound keys | Pending | Pending |
| Disable, save, restart; default and changed config persist | Pending | Pending |
| Join a SlashBlade server without the addon installed | Pending | Pending |
| Dedicated server with addon installed (diagnostic only) | Pending | Pending |

Local wrapper build attempts on both projects stopped at the Gradle distribution download with network unreachable, before compilation. CI is the next build validation path. Do not publish a stable binary until both builds and in-game checks succeed.
