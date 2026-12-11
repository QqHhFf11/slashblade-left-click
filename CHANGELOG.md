# Changelog

## 1.1.0 (pending validation)

- Added an opt-in client setting, `allowOffhandRightClick` (default false), for normal offhand item use while holding a SlashBlade in the main hand.
- Gate offhand use-on-block before prediction or packet submission, and distinguish genuine use binding clicks/holds from synthetic attack holds without physical-key polling.
- Kept existing left-click input handlers, SlashBlade detection, main-hand air/item-use interception and block/entity interaction order.
- Added English and Simplified Chinese configuration labels and tooltips.
- Added Forge's config screen and reused NeoForge's existing config screen factory.
- Made the Forge connection-screen display test explicitly client-only-compatible; no new network channels or synchronized configuration.
- Organized the two independent Gradle projects, added MIT licensing and a two-version CI build.

## 1.0.0

- Original manually implemented left-click SlashBlade functionality, imported from the supplied 1.0.0 source archives.
