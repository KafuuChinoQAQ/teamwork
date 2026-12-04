# Manifest 与 Android 组件详解

## 1. 应用身份与顶层配置

解码文件：[`AndroidManifest.decoded.xml`](AndroidManifest.decoded.xml)

| 字段 | 值 | 含义/边界 |
|---|---|---|
| 包名 | `com.ximalaya.ting.lite` | 设备上的 Android 包标识。 |
| versionName / versionCode | `1.7.12.3` / `25` | 本次样本版本。 |
| 应用标签 | `Ximalaya Lite` | Manifest 通过编译资源 ID 引用，文本由资源表解析。 |
| minSdk / targetSdk | 18 / 26 | 声明的 Android API 兼容范围；不能据此确定实际运行设备版本。 |
| Application 类 | `com.ximalaya.ting.android.framework.RealApplication` | Manifest 指定的 Application 实现入口。 |
| `allowBackup` | `false` | Manifest 属性值。这里仅记录配置，不扩展为安全结论。 |
| `usesCleartextTraffic` | `true` | 应用级 Manifest 属性允许 cleartext 流量；不证明某次会话实际传输了明文。 |
| `networkSecurityConfig` | 资源 ID `@7F120003`，对应 `res/xml/d.xml` | 解码内容另存为 [`network-security-config.decoded.xml`](network-security-config.decoded.xml)。 |

`d.xml` 解码结果包含 `debug-overrides` 和 `user` trust anchor 配置。不同 Android 版本、构建/调试状态以及请求 URL 都会影响实际行为，因此应把它理解为静态声明。

## 2. 组件数量

Androguard 解码后的 Manifest 中共有以下声明（Activity-alias 单独计数）：

| 组件类型 | 声明数 | 主要用途 |
|---|---:|---|
| Activity | 51 | 页面、登录、主界面、Web、广告及第三方 SDK 页面。 |
| Activity-alias | 3 | 微信分享/支付回调别名。 |
| Service | 24 | 播放、下载、推送、更新、上传和 SDK 后台工作。 |
| BroadcastReceiver | 10 | 播放控制、系统网络状态和推送消息等广播入口。 |
| ContentProvider | 13 | 数据库、偏好设置、文件和跨进程状态访问接口。 |

组件计数按 Manifest 声明项计算；其中不少组件来自集成的第三方 SDK。不要把组件总量解释为应用自研模块数量。

## 3. 主要业务组件

| 组件/组件组 | Manifest/代码线索 | 说明 |
|---|---|---|
| 应用启动与主界面 | `WelComeActivity` 有 `MAIN`/`LAUNCHER`；`MainActivity` 有自定义 Intent Filter | 启动 Activity 与主界面 Activity 是不同条目。`MainActivity` 接受 `uting://open` 和 `audio/*` 类型的 SEND Intent。 |
| Web 与登录 | `WebActivity`、Lite `LoginActivity`、短信登录 Activity、SSO Activity | 承载 Web、账号或授权页面的组件。实际页面流和调用条件未动态观察。 |
| 播放器 | `XmPlayerService`、`PlayerReceiver`、`WireControlReceiver` | 播放服务和两个 Receiver 声明在 `:player` 进程；PlayerReceiver 处理播放/暂停、前后切换和关闭等 action。见 [PlayerReceiver.java](/home/sophia/teamwork/himalayas/apk解包_喜马拉雅极速版_v1.7.12.3/analysis/jadx_full/sources/com/ximalaya/ting/android/opensdk/player/receive/PlayerReceiver.java:22) 与 [XmPlayerService.java](/home/sophia/teamwork/himalayas/apk解包_喜马拉雅极速版_v1.7.12.3/analysis/jadx_full/sources/com/ximalaya/ting/android/opensdk/player/service/XmPlayerService.java:65)。 |
| 下载 | 喜马拉雅 `DownloadService`、`DownloadXmlyFullService` 和字节跳动下载服务 | `DownloadService` 从启动 Intent 读取 URL、文件名和保存路径，并包含 HTTP(S) URL 下载与本地文件写入实现。该服务还包含游戏/广告 APK 下载分支，不能直接等同于全部音频离线下载路径。 |
| 推送 | 小米、Vivo、华为及 ColorOS 相关 Service/Receiver | 样本集成多家厂商推送组件。设备实际选择哪条推送链路、是否注册令牌未动态观察。 |
| 广告与统计 | 字节跳动广告组件、统计 Collector、日志上传 Service | Manifest 显示相关组件声明；URL、数据字段和执行条件仍须结合 DEX/运行时证据。 |
| 本地数据 | Track、SharedData、Database、SharedPreferences 等 Provider | Provider 声明用于区分本地/跨进程接口；具体 URI 路径、返回字段需查看实现和调用处。 |

## 4. 显式 exported 组件与接口

下表仅列 Manifest 中显式写有 `android:exported="true"` 的组件。这个声明描述组件配置，不证明外部调用已发生。

| 类型 | 组件 | 进程/权限/authority | 接口用途线索 |
|---|---|---|---|
| Activity | `com.ximalaya.ting.android.host.activity.web.WebActivity` | 默认进程 | Web 页面入口；没有显式组件权限属性。 |
| Activity | `com.ximalaya.ting.android.main.activity.sso.SsoAuthorizeActivity` | 默认进程 | SSO 授权页面入口。 |
| Activity | `com.alipay.sdk.app.PayResultActivity`、`AlipayResultActivity` | 默认进程 | 支付 SDK 结果页面。 |
| Activity-alias | `com.ximalaya.ting.lite.wxapi.WXEntryActivity` | 指向微信 Entry Activity | 微信回调别名。 |
| Activity-alias | `com.ximalaya.ting.android.wxapi.WXPayEntryActivity`、`com.ximalaya.ting.lite.wxapi.WXPayEntryActivity` | 指向微信支付 Activity | 微信支付回调别名。 |
| Service | `com.xiaomi.mipush.sdk.PushMessageHandler` | 默认进程 | 小米推送组件。 |
| Service | `com.vivo.push.sdk.service.CommandClientService` | 默认进程 | Vivo 推送组件。 |
| Service | `com.cm.base.infoc.base.MyJobService` | 权限 `android.permission.BIND_JOB_SERVICE` | JobService；存在权限约束字段。 |
| Receiver | `PlayerReceiver`、`WireControlReceiver` | `:player` 进程 | 播放器自定义控制广播和系统媒体按钮。 |
| Receiver | 小米网络状态 Receiver、字节跳动统计 Collector | 默认进程 | 系统网络状态或 SDK 采集器接口。 |
| Provider | `TrackContentProvider`、`TingSharedDataContentProvider`、`OppoSpeechControllerProvider` | 分别具有 Manifest `authorities` | Provider authority 见解码 Manifest；不据此猜测数据内容。 |

另有一些条目未显式写 `exported`，以及带 Intent Filter 的 Activity/Service/Receiver。对此不在本文件里统一推断可达性：目标 SDK、组件类型和 Android 系统版本会影响默认解析规则。精确字段应直接查 Manifest 行并结合目标系统验证。

## 5. 深链接、Intent Filter 与回调

Manifest 可见的代表性 Filter：

| 组件 | Action / Category / Data | 说明 |
|---|---|---|
| `WelComeActivity` | `MAIN` + `LAUNCHER` | 系统桌面启动入口。 |
| `WelComeActivity` | `VIEW`，scheme `xmtrace`、host `open`；另有 scheme `itingwelcom`、host `open` | 自定义 URI 路由。 |
| `MainActivity` | `VIEW`，scheme `uting`、host `open`；`BROWSABLE` | 应用链接/路由入口。 |
| `MainActivity` | `SEND`，MIME `audio/*` | 接收其他组件分享/发送的音频类型内容。 |
| QQ SDK `AuthActivity` | `VIEW` + `BROWSABLE`，scheme `tencent100261563` | QQ SDK 回调 scheme。 |
| 微信支付 Activity | `VIEW`，scheme `wx0e84b03479970203` | 微信支付回调 scheme。 |
| 玩家 Receiver | 播放、暂停、上/下一条、关闭等自定义 action | 播放控制广播入口。 |
| WireControlReceiver | `android.intent.action.MEDIA_BUTTON` | Android 媒体按键接口。 |

此外，Manifest 声明了广告/分享/支付/推送 SDK 组件的 Intent Filter。完整内容见解码 Manifest；本表只摘录与应用系统边界相关的代表性入口。

## 6. 权限声明

Manifest 中有 26 条 `uses-permission` 声明，去重后为 20 个权限名；存在重复声明。权限声明表示 APK 请求/声明能力，不证明运行时已经获准或调用。

| 类别 | Manifest 权限（去重后） |
|---|---|
| 网络与网络状态 | `INTERNET`、`ACCESS_NETWORK_STATE`、`ACCESS_WIFI_STATE`、`CHANGE_NETWORK_STATE` |
| 存储 | `READ_EXTERNAL_STORAGE`、`WRITE_EXTERNAL_STORAGE` |
| 设备/位置/日历 | `READ_PHONE_STATE`、`ACCESS_COARSE_LOCATION`、`ACCESS_FINE_LOCATION`、`READ_CALENDAR`、`WRITE_CALENDAR` |
| 后台/界面能力 | `FOREGROUND_SERVICE`、`WAKE_LOCK`、`VIBRATE`、`SYSTEM_ALERT_WINDOW`、`WRITE_SETTINGS`、`GET_TASKS`、`REQUEST_INSTALL_PACKAGES` |
| 厂商/应用自定义 | `com.xiaomi.permission.AUTH_SERVICE`、`com.ximalaya.ting.lite.permission.MIPUSH_RECEIVE`、`com.coloros.mcs.permission.RECIEVE_MCS_MESSAGE` |

应用也定义了自己的 `com.ximalaya.ting.lite.permission.MIPUSH_RECEIVE` 权限。需要查看完整声明值和保护级别时，查解码 Manifest 中 `<permission>` 元素。

## 7. 作为数据流图输入时的建模建议

- 将用户、Android 系统、其他应用/路由方、喜马拉雅 Passport/业务服务、第三方授权/支付服务、CDN、推送服务作为边界外实体候选。
- 将 Activity/应用业务模块、播放器 `:player` 进程、下载 Service、SDK 处理作为系统内部过程候选。
- exported Provider/Activity/Receiver 和 Intent scheme 是“声明接口”；应画出接口边界，但不要标记为已经被外部应用调用。
- 对 URL builder、字符串常量和权限声明支撑的远端流使用“代码线索/待验证”标记；只有具体调用链或动态观察支持时，才升级证据等级。
- Provider 的数据库内容、登录请求中的字段、推送消息内容和统计 payload 不能仅凭组件名推定。

本文件描述应用结构与接口，不做 STRIDE 威胁识别或安全评级。
