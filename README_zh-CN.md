# SlashBlade Left Click（拔刀剑左键攻击）

[English](README.md) · [CurseForge](https://www.curseforge.com/minecraft/mc-mods/left-click-slashblade) · [问题反馈](https://github.com/QqHhFf11/slashblade-left-click/issues)

本模组是非官方客户端辅助模组，将拔刀剑的鼠标右键攻击改为鼠标左键攻击。与 Minecraft、Forge、NeoForge 或 SlashBlade 官方无隶属关系。

## 支持版本

| Minecraft | 本工程使用的 Mod Loader | Java |
| --- | --- | --- |
| 1.20.1 | Forge 47.3.7 | 17 |
| 1.21.1 | NeoForge 21.1.229 | 21 |

请选用与游戏版本及 Loader 一致的发布文件，并安装对应版本的拔刀剑（例如与游戏版本和 Loader 匹配的 SlashBlade: Resharped）及其必要前置。本模组在运行时识别拔刀剑，不打包拔刀剑，也未将其声明为强制加载依赖。不保证与所有分支或其他输入修改模组兼容。

## 安装与使用

1. 安装对应的 Mod Loader 和拔刀剑。
2. 将本模组对应版本的 JAR 放入客户端实例的 `mods/` 目录。
3. 主手持有拔刀剑时，使用鼠标左键执行攻击；主手普通物品保持原版操作。

本模组设计为客户端专用，不新增网络消息或同步配置。服务端按拔刀剑自身的正常要求安装拔刀剑即可，不需要安装本辅助模组。本模组不面向 dedicated server 安装；1.1.0 尚未实测独立服务端加载和多人联机。

## 可选副手右键使用（1.1.0）

进入 Mods → SlashBlade Left Click → Config，开启「允许副手右键使用」。Forge 提供单个开关，点击完成后保存；NeoForge 使用内置配置界面，选择客户端配置并保存。

设置保存在游戏实例的 `config/leftsb-client.toml`：

```toml
allowOffhandRightClick = false
```

默认关闭，保持原来的物品使用拦截行为。

开启后，主手持拔刀剑时允许副手正常使用盾牌、食物、弓等物品，主手右键的物品使用路径仍被拦截。副手对方块使用物品（包括火把等 BlockItem 的放置）也仅在开启且真正按下使用物品绑定键时允许。主手方块交互和实体交互保留原版/Loader 优先级；本模组不拦截实体交互。关闭选项时，依赖副手物品触发的特殊模组方块交互可能一并受到限制。

原左键处理不变；按住左键形成的模拟使用状态不应主动触发副手物品使用。使用副手时，请独立按正常的「使用物品」绑定键。

1.1.0 尚未在真实游戏环境中验证。参见[验证清单](VALIDATION.md)。

## 构建

两个子目录为独立的 Gradle 工程。分别使用 JDK 17 和 JDK 21，在对应目录执行：

```sh
./gradlew build
```

Windows 使用 `gradlew.bat build`。输出位于各自的 `build/libs/`，安装普通 JAR 而非 sources JAR。CI 分别构建两个工程。Gradle 分发包及构建依赖由 Gradle 下载，未打包进仓库。

## AI 使用说明

两个版本的原始功能均由 qhf 人工编写。原始开发过程中曾向 AI 咨询技术问题及实现方案，但未直接使用 AI 生成的代码。从可选副手右键功能开始引入 AI 辅助代码实现，后续开发与维护也可能使用 AI。项目设计、测试和发布管理由 qhf 负责。

## 许可证

项目自身代码采用 [MIT License](LICENSE)，版权归 qhf（2026）。保留的第三方模板许可证和声明见 [THIRD_PARTY_NOTICES](THIRD_PARTY_NOTICES/README.md)。
