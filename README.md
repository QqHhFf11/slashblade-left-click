# SlashBlade Left Click

[简体中文](README_zh-CN.md) · [CurseForge](https://www.curseforge.com/minecraft/mc-mods/left-click-slashblade) · [Issues](https://github.com/QqHhFf11/slashblade-left-click/issues)

An unofficial client-side add-on that changes SlashBlade attacks from right mouse button to left mouse button. It is not affiliated with Minecraft, Forge, NeoForge, or SlashBlade.

## Supported versions

| Minecraft | Loader used in the project | Java |
| --- | --- | --- |
| 1.20.1 | Forge 47.3.7 | 17 |
| 1.21.1 | NeoForge 21.1.229 | 21 |

Use the release matching your Minecraft version and loader. Install a compatible version of SlashBlade (e.g. SlashBlade: Resharped for the matching game and loader, with its required dependencies). This add-on uses runtime detection of SlashBlade and does not bundle or declare a hard dependency on it. Compatibility with every SlashBlade fork or other input-modifying mod is not guaranteed.

## Installation and usage

1. Install the appropriate loader and SlashBlade in your Minecraft instance.
2. Place the matching SlashBlade Left Click JAR in the client's `mods/` directory.
3. Hold a SlashBlade in your main hand and use the left mouse button to perform its attacks. Ordinary items retain normal controls.

This add-on is designed to run on the client; it introduces no custom network messages or synchronized configuration. The server needs the normal SlashBlade installation as required by SlashBlade itself, not this add-on. Installing this add-on on a dedicated server is neither intended nor needed; dedicated-server loading and multiplayer compatibility for 1.1.0 are not yet verified.

## Optional offhand right-click (1.1.0)

Enable **Allow offhand right-click** in Mods → SlashBlade Left Click → Config. Forge uses a single toggle and Done; NeoForge uses its built-in configuration screen (select the client configuration and save changes).

The client settings are stored in `config/leftsb-client.toml` in your game instance:

```toml
allowOffhandRightClick = false
```

Default: **off**, preserving the original item-use interception.

When on, normal offhand item use (e.g. shield, food or bow) is allowed with a SlashBlade in the main hand; main-hand item use through the right-click item-use path stays intercepted. Offhand item use on blocks (including placement of torches and other block items) is also allowed only when the setting is on and the Use Item binding is genuinely activated. Main-hand block activation and entity interaction retain vanilla/loader priority; the addon does not intercept entity interactions. Offhand item-dependent interactions with modded blocks may be suppressed when offhand item use is disabled.

Left-click handling is unchanged. An attack-generated synthetic use hold must not start offhand item use; use the normal Use Item binding independently for offhand use.

The 1.1.0 feature has not yet been verified in a live game. See [the validation checklist](VALIDATION.md).

## Building

Each subdirectory is an independent Gradle project. Clone this repository and run from its root, using the indicated JDK for each command:

```sh
cd forge-1.20.1
./gradlew build
# JDK 21 in a separate shell:
cd ../neoforge-1.21.1
./gradlew build
```

On Windows use `gradlew.bat build`. Output is in each project's `build/libs/`; use the regular JAR, not the sources JAR. The CI builds both independently. Build dependencies and the Gradle distributions are downloaded by Gradle and are not included here.

## AI Assistance

The original functionality in both versions was written manually by qhf. AI was consulted during the original development for technical questions and implementation ideas, but no AI-generated code was directly used. AI-assisted code implementation began with the optional offhand right-click feature and may be used in future development and maintenance. Project design, testing and release management are the responsibility of qhf.

## License

The project's own code is licensed under the [MIT License](LICENSE), copyright (c) 2026 qhf. Retained third-party template notices are in [THIRD_PARTY_NOTICES](THIRD_PARTY_NOTICES/README.md).
