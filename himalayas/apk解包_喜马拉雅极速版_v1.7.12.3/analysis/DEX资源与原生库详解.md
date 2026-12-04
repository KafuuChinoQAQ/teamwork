# DEX、资源与原生库详解

## 1. DEX 字节码与 JADX 输出

APK 根目录中有两个原始 DEX：

| 文件 | 大小 | 说明 |
|---|---:|---|
| `classes.dex` | 8,683,692 字节 | 第一个 Dalvik/ART 字节码容器。 |
| `classes2.dex` | 5,142,436 字节 | 第二个 DEX，APK 使用 MultiDex。 |

JADX 1.5.7 将 DEX 转换为便于浏览的 Java-like 源码，结果在 [`jadx_full/sources/`](jadx_full/sources/)，资源在 [`jadx_full/resources/`](jadx_full/resources/)。工具处理约 6,439 个输入项，写出约 6,933 个 `.java` 文件。输出包含应用包、Android 支持库和多个第三方 SDK；不要把该文件数当作应用自研类数。

### 怎样阅读反编译结果

- 反编译代码不是原始 Java/Kotlin 源码，局部变量名、控制流和泛型可能被重建或改写。
- 代码含 JADX 自动注释（如 `loaded from: classes2.dex`、`JADX WARN`）。若方法标注反编译错误，不以该伪源码独立支撑结论。
- 有些包/类/方法名被压缩为单字母，不能只凭名称判断业务语义；应使用调用关系、Manifest 类名、URL 构造器及常量交叉核验。
- JADX 本次报告 7 个方法反编译错误；错误方法可能仍有对应 Java 文件，但内容可能缺失或不完整。
- 首轮安静模式输出保留在 `jadx_partial/`；后续完整输出在 `jadx_full/`。阅读和引用应优先使用后者。
- 反编译资源不是可直接构建的项目；这次没有生成 Gradle 工程，也没有重新打包 APK。

### 可复核的业务类示例

- [LoginUrlConstants.java](/home/sophia/teamwork/himalayas/apk解包_喜马拉雅极速版_v1.7.12.3/analysis/jadx_full/sources/com/ximalaya/ting/android/loginservice/LoginUrlConstants.java:7)：含 Passport host、密码/短信/第三方登录 URL 构造方法。存在 URL builder 不证明用户执行了登录。
- [DownloadService.java](/home/sophia/teamwork/himalayas/apk解包_喜马拉雅极速版_v1.7.12.3/analysis/jadx_full/sources/com/ximalaya/ting/android/framework/service/DownloadService.java:134)：从启动 Intent 获取下载字段；`HttpURLConnection`/GET/Range 和 `RandomAccessFile` 写入流程位于该文件后部。URL 的 scheme 与内容由调用方传入，不能只凭该类断定下载的是音频。
- [PlayerReceiver.java](/home/sophia/teamwork/himalayas/apk解包_喜马拉雅极速版_v1.7.12.3/analysis/jadx_full/sources/com/ximalaya/ting/android/opensdk/player/receive/PlayerReceiver.java:22)：分发播放器控制 action；与 Manifest 中 `:player` 进程声明互相印证。
- [XmPlayerService.java](/home/sophia/teamwork/himalayas/apk解包_喜马拉雅极速版_v1.7.12.3/analysis/jadx_full/sources/com/ximalaya/ting/android/opensdk/player/service/XmPlayerService.java:65)：播放器 Service 类和回调/播放状态管理线索；不代表已完整还原底层媒体协议。

## 2. 资源、Assets 与数据文件

APK 中共有 1,878 个以 `res/` 开头的条目，资源格式包括 XML、PNG、WebP 等。大多数布局与 Android XML 在 APK 内是编译后的二进制格式；Androguard 解码了 Manifest、资源表，以及 Manifest 引用的 `res/xml/d.xml`。其他 XML 若未单独解码，直接打开仍可能不可读。

`resources.arsc` 是 Android 编译资源表，大小约 644 KiB。Androguard 的 [`resources.txt`](resources.txt) 是资源 ID/公共名称导出，不代表所有字符串、布局和主题都已完整还原。Manifest 中的 `@7F...` 是资源 ID，需对照资源表或 JADX 导出的资源理解。

Assets 常见条目包括：

- `assets/albumDetailTemplate/`：专辑详情相关 HTML、CSS、JavaScript。
- `assets/cmgamesdk_*.json`：游戏 SDK 配置/分类数据。
- `assets/com.tencent.open.config.json`：QQ Open SDK 配置。
- `assets/trace.cfg`、`assets/tt_mime_type.pro`：追踪/媒体类型配置类资源。
- `assets/ya/`：JavaScript 文件。
- `assets/libwbsafeedit*`：文件名含 `x86`、`x86_64` 等标识的 SDK 二进制资源。这些位于 `assets/`，不能与 `lib/<ABI>/*.so` 原生库目录混为一谈。
- Lottie JSON、图像和其他 UI 资源：应用动画/图标素材。

Assets 或资源中的配置/URL 只能证明样本包含这些内容；是否启用、何时加载或发送数据，需进一步追踪调用点或运行时行为。

## 3. ELF 原生库

APK 的 `lib/` 下共有 18 个 `.so` 文件，全部位于 `lib/armeabi/`，合计约 3.14 MB。这是 32 位 ARM 原生库目录。文件名只能提供有限线索，不据此确认内部功能。

| 原生库 | 大小（字节） | 备注 |
|---|---:|---|
| `libBugly.so` | 161,344 | 名称与崩溃 SDK 相关；行为需看实现。 |
| `libCtaApiLib.so` | 296,828 | 运营商/SDK 相关命名。 |
| `libdetect.so` | 13,724 | 仅记录名称。 |
| `libencrypt.so` | 382,696 | 加密相关命名，不代表具体算法或用途。 |
| `libframesequence.so` | 202,656 | 媒体/图像处理相关命名。 |
| `liblogin_encrypt.so` | 17,820 | 登录/加密相关命名。 |
| `libmarsxlog.so` | 144,696 | 日志库相关命名。 |
| `libmediadatacryto.so` | 21,988 | 媒体/密码学相关拼写；仅作文件名记录。 |
| `libnative-gamesdk.so` | 184,820 | 游戏 SDK 相关命名。 |
| `libnms.so` | 117,212 | 仅记录名称。 |
| `libpl_droidsonroids_gif.so` | 99,248 | GIF 相关库命名。 |
| `libsoundbalance.so` | 21,920 | 音频相关命名。 |
| `libsoundtouch.so` | 50,372 | 音频处理库命名。 |
| `libstlport_shared.so` | 449,208 | C++ 运行库命名。 |
| `libtobEmbedEncrypt.so` | 13,964 | 加密相关 SDK 命名。 |
| `libutility.so` | 30,232 | 工具库命名。 |
| `libweibosdkcore.so` | 21,744 | 微博 SDK 相关命名。 |
| `libxmediaplayerv7.so` | 906,736 | 媒体播放器相关命名。 |

### 自制 ELF/CFG 程序的适用边界

自制程序 `native_version/elfcfg` 接收 ELF 文件，并且只接受 ELF64、小端、x86-64。它输出的是函数级控制流图（CFG），不是系统级数据流图（DFD）。此 APK 的 `lib/armeabi/*.so` 是 32 位 ARM，不能交给该程序正确解码。APK 之外形似二进制的 `assets/libwbsafeedit_x86*` 也要先用 `file`/ELF 头核验，不能只从文件名推断格式或 ABI。

如需进一步分析原生库，应使用支持 ARM ELF 的外部解析器/反汇编器，并先核实每个库的 ELF class、endianness、machine、符号/剥离状态。当前本目录未输出原生库反汇编。

## 4. 条目与文件类型统计

ZIP 中常见条目后缀数量：

| 后缀 | 条目数 | 用途概览 |
|---|---:|---|
| `.xml` | 965 | Android 编译资源 XML 条目。 |
| `.png` | 871 | UI/SDK 图像资源。 |
| `.webp` | 50 | 图像资源。 |
| `.kotlin_metadata` | 249 | Kotlin 元数据。 |
| `.aidl` | 32 | Binder 接口定义/SDK 接口条目。 |
| `.so` | 18 | `lib/armeabi/` 原生库。 |
| `.json` | 13 | 配置、动画或业务资源。 |
| `.dex` | 2 | Android 字节码。 |

计数来自 APK ZIP 条目名，不包括目录占用开销；完整路径、压缩大小、解压大小和 CRC 可查询 [`apk条目清单.csv`](apk条目清单.csv)。
