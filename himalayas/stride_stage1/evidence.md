# 证据清单与分析记录

## 目标工件

- APK：`himalayas/喜马拉雅极速版 v1.7.12.3.apk`
- SHA-256：`9705c358796652fa631ac8b9061a50546804b81001003f976172c6fb006251d3`
- 文件类型：Android package，ZIP 容器。
- APK 内容：`AndroidManifest.xml`、`classes.dex`、`classes2.dex`、资源、`lib/armeabi/*.so` 和 Assets。
- Manifest 静态解析：包名 `com.ximalaya.ting.lite`，版本 `1.7.12.3`（versionCode 25），标签 `Ximalaya Lite`，minSdk 18，targetSdk 26。
- 原生库 ABI：当前 APK 列出的原生库仅位于 `lib/armeabi/`（32 位 ARM）。
- 完整 ZIP 解包：`himalayas/apk解包_喜马拉雅极速版_v1.7.12.3/`，包含 APK 原始条目；解码/反编译结果及说明文件位于其 `analysis/` 子目录。目录当前约 173 MB（含首轮中间产物 `analysis/jadx_partial/` 和主输出 `analysis/jadx_full/`）。解包导览、组件/权限说明、DEX/资源/原生库说明、[流程与工具记录](</home/sophia/teamwork/himalayas/apk解包_喜马拉雅极速版_v1.7.12.3/analysis/解包流程与工具记录.md>)和 2,252 条目的 CSV 索引也在该目录中。

## 工具与方法

| 工具 | 用途 | 结果/限制 |
|---|---|---|
| `unzip -Z1` / `unzip -p` | APK ZIP 条目盘点、读取 DEX/Assets | 确认 DEX、原生库、JSON 配置和静态资源。 |
| 自制 `native_version/elfcfg` | 按用户偏好优先检查自制程序 | 对 APK 执行 `--info` 时因 ZIP 魔数 `PK\003\004` 而拒绝。程序输入为 ELF；代码/文档表明只支持 ELF64 小端 x86-64、生成函数级 CFG。APK 只有 armeabi 原生库，所以本次没有可兼容的 APK 内 ELF 输入。 |
| `unzip` | 将 APK 全部 2,252 个条目解压到 `himalayas/apk解包_喜马拉雅极速版_v1.7.12.3/` | 原始 APK 条目均在 `himalayas/` 内保留；未安装或运行 APK。 |
| `androguard 4.1.4`（临时 Python venv） | 解码 Manifest、资源表和二进制 network config | 产物为 `analysis/AndroidManifest.decoded.xml`、`analysis/resources.txt`、`analysis/network-security-config.decoded.xml`。 |
| `jadx 1.5.7` + Eclipse Temurin JRE 17.0.21.1+2（临时工具目录） | DEX 反编译成 Java 并解析资源 | 完整结果在 `analysis/jadx_full/`。JADX 报告 7 个方法反编译错误；混淆类名和错误方法需谨慎解释。JRE SHA-256：`5a092a0bc21de4c3d855480edd7945be9cfe157b38cdb84dac280511893bb009`；JADX ZIP SHA-256：`1755e4242ade71a077438723689f404079592ec7764a3a0572f98fef94ebcbf3`。工具本体未放进 APK 解包树。 |
| Python 标准库 ZIP/正则 | 检索 DEX 可打印字符串 | 仅辅助发现 host/path、字段名和 SDK 文本；字符串出现不证明运行时访问。 |
| `strings` | 辅助检查 DEX 中可打印线索 | 输出受噪声和脱离类/方法上下文影响，仅作辅助，不单独支撑精确数据流断言。 |

本机原先未发现 `apktool`、`jadx`、`aapt`、`apkanalyzer`、`adb`；依用户授权，从 JADX 上游获取 JADX/JRE，并使用临时 Androguard 环境完成解码。未进行动态安装、运行或网络抓包。PDF 文本通过临时 `pypdf` 虚拟环境提取，重点核对课件第 105–109 页。

上游工具资料：[JADX 官方仓库及使用说明](https://github.com/skylot/jadx)、[JADX 1.5.7 官方 Release](https://github.com/skylot/jadx/releases/tag/v1.5.7)、[Androguard AXML 工具文档](https://androguard.readthedocs.io/en/latest/tools/tools.html)、[Eclipse Temurin 官方下载 API 文档](https://adoptium.net/installation/ci-scripts/)。JADX 官方说明指出反编译不保证覆盖全部代码；本次记录的七处方法错误也按此限制处理。

## 关键静态证据

### APK 条目与平台组件

- `AndroidManifest.xml`：包身份、版本、SDK、权限和组件声明。
- `classes.dex`、`classes2.dex`：应用及 SDK 代码的 DEX 文件。
- `lib/armeabi/libxmediaplayerv7.so`、`lib/armeabi/libsoundtouch.so`、`lib/armeabi/libencrypt.so` 等：32 位 ARM 原生库。名称可提示用途，但不能仅凭文件名确认内部行为。
- Manifest 组件清单中存在 `MainActivity`、登录/Web Activity、`XmPlayerService`、`DownloadService`、`DownloadXmlyFullService`、推送处理服务/接收器、`UploadService`、播放器接收器及多个 ContentProvider。
- 解码 Manifest 显示 `WebActivity`、播放器 `PlayerReceiver`/`WireControlReceiver`、微信入口和支付 Activity-alias、SSO Activity，以及 `TrackContentProvider`、`TingSharedDataContentProvider`、Oppo Speech Provider 显式 `exported="true"`；同时存在多个 authority Provider。详情见 `analysis/AndroidManifest.decoded.xml` 第 73–157 行。声明不证明已有外部调用。
- `XmPlayerService` 与播放器 Receiver 在 `:player` 进程；[PlayerReceiver.onReceive](/home/sophia/teamwork/himalayas/apk解包_喜马拉雅极速版_v1.7.12.3/analysis/jadx_full/sources/com/ximalaya/ting/android/opensdk/player/receive/PlayerReceiver.java:22) 处理播放/暂停、切换和关闭等 action。
- Manifest 权限包括 `INTERNET`、网络/Wi-Fi 状态、外部存储读写、`READ_PHONE_STATE`、粗略/精确位置、日历读写、前台服务、唤醒锁、悬浮窗和系统设置等。声明权限不等于已授权或实际调用。
- Manifest 声明 `android:usesCleartextTraffic="true"`，并引用 `res/xml/d.xml` 网络安全配置。解码文件 `analysis/network-security-config.decoded.xml` 含 `debug-overrides` 的 user trust anchor；静态配置不等于观察到明文网络会话。

### DEX 和资源字符串

- DEX 包含喜马拉雅端点字符串，例如 `passport.ximalaya.com`、`mobile.ximalaya.com`、`live.ximalaya.com`、`location.ximalaya.com`、`ad.ximalaya.com`、`adse.ximalaya.com`。
- JADX 的 [LoginUrlConstants](/home/sophia/teamwork/himalayas/apk解包_喜马拉雅极速版_v1.7.12.3/analysis/jadx_full/sources/com/ximalaya/ting/android/loginservice/LoginUrlConstants.java:7) 定义默认 `https://passport.ximalaya.com/`，并生成密码登录、nonce、短信、第三方 code/token 路由，如 `mobile/login/pwd/v2`、`mobile/sms/v2/send`、`thirdparty-mobile/v1/auth/{id}/accessByCode`。host 可依环境变化。
- DEX 包含音频/媒体端点字符串，例如 `audio.xmcdn.com`、`audio2.xmcdn.com`、`audio.pay.xmcdn.com`，并包含播放、下载及 track 相关字符串。
- JADX [DownloadService.onStartCommand](/home/sophia/teamwork/himalayas/apk解包_喜马拉雅极速版_v1.7.12.3/analysis/jadx_full/sources/com/ximalaya/ting/android/framework/service/DownloadService.java:134) 从 Intent 读取 `download_url`、`file_name`、`save_path`；[DownloadService.b](/home/sophia/teamwork/himalayas/apk解包_喜马拉雅极速版_v1.7.12.3/analysis/jadx_full/sources/com/ximalaya/ting/android/framework/service/DownloadService.java:412) 用 `HttpURLConnection` 执行 GET，可发 Range 请求，再以 `RandomAccessFile` 写入临时文件并完成后改名（约第 456–550 行）。服务还含广告/游戏 APK 下载逻辑，不能据此断言所有音频下载都经过此服务。
- Manifest 声明主入口/路由 schemes 和 `audio/*` Intent Filter；微信、QQ、支付及 SSO 回调组件可见。调用方行为和具体载荷未观察。
- DEX 包含第三方身份/支付/分享相关回调组件和 OAuth/支付 URL 字符串，例如微信、微博、QQ、支付宝及运营商认证 SDK。字符串中的 `openid`、`access_token` 等只作为代码线索，不据此推断具体外发字段。
- DEX 包含统计/诊断相关端点字符串，例如 `mermaid.ximalaya.com`、`xdcs-collector.ximalaya.com`、Bugly 和字节跳动相关域名；APK 另有日志上传服务组件。
- DEX 和 Manifest 中存在小米、Vivo、华为等推送组件/字符串，表示包含相应 SDK 适配线索，不证明某一设备运行时启用这些通道。
- Assets 中含广告配置 `assets/cmgamesdk_ad_config.json`、第三方配置 `assets/com.tencent.open.config.json` 及专辑详情 Web 资源。静态配置不证明其必定被展示或请求。
- 静态代码中混有测试/预发布 host 与运行时环境选择逻辑；报告区分代码可见的路由构造和实际运行请求，未将其全部视为生产服务。Manifest 的 cleartext 策略与代码中 HTTP/HTTPS URL 只说明配置/路由线索，未据此推断某次会话。

## 自制工具适用性核查

自制程序位于 `native_version/`。运行 `native_version/elfcfg --info himalayas/喜马拉雅极速版 v1.7.12.3.apk` 返回“不是 ELF 文件”，魔数为 `50 4b 03 04`。源码 `native_version/src/main.cpp` 的命令帮助描述输入为 ELF 文件并将默认输出称为控制流图；`native_version/src/elf/ElfHeaderView.cpp` 检查 ELF64、小端和 `EM_X86_64`。本 APK 的 native 库均在 `lib/armeabi/`，故不能直接用于本 APK 原生代码解码。该程序的 CFG 与作业所需系统级 DFD 也属于不同分析对象。

## 证据等级约定

- **直接静态证据**：APK 条目、Manifest 字段、组件/权限清单、资源文件和 DEX 字符串本身确实存在。
- **静态推断**：把播放器服务与音频 CDN、下载服务与本地路径、登录 Activity 与认证服务、上传组件与统计端点等关联为可能数据流。未动态观察，图中以虚线表示。
- **未知/待验证**：请求是否实际发出、调用条件、字段内容、协议细节、数据是否加密、授权状态、后台服务器内部结构、日志保留策略及文件加密方式。

## 可复核命令

```sh
unzip -Z1 'himalayas/喜马拉雅极速版 v1.7.12.3.apk'
unzip -p 'himalayas/喜马拉雅极速版 v1.7.12.3.apk' AndroidManifest.xml
unzip -p 'himalayas/喜马拉雅极速版 v1.7.12.3.apk' classes.dex | strings -n 6
native_version/elfcfg --info 'himalayas/喜马拉雅极速版 v1.7.12.3.apk'
unzip -q 'himalayas/喜马拉雅极速版 v1.7.12.3.apk' -d 'himalayas/apk解包_喜马拉雅极速版_v1.7.12.3'
androguard axml -i 'himalayas/喜马拉雅极速版 v1.7.12.3.apk' -o 'himalayas/apk解包_喜马拉雅极速版_v1.7.12.3/analysis/AndroidManifest.decoded.xml'
androguard arsc -i 'himalayas/喜马拉雅极速版 v1.7.12.3.apk' -o 'himalayas/apk解包_喜马拉雅极速版_v1.7.12.3/analysis/resources.txt'
jadx -d 'himalayas/apk解包_喜马拉雅极速版_v1.7.12.3/analysis/jadx_full' 'himalayas/喜马拉雅极速版 v1.7.12.3.apk'
```

本机 Androguard/JADX/JRE 位于临时工具/venv 目录而非 PATH；复跑需准备同版本工具或改用实际路径。JADX 输出是便于阅读的反编译伪源码，七个错误方法不用于确定性结论。报告没有把静态分析称为动态跟踪。
