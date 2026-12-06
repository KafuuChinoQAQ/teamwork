# 喜马拉雅极速版：威胁分析详情（STRIDE）

> 对应课件《软件安全原理》第九章第 107 页"威胁建模方法总流程"第 2 步"识别威胁"：根据 STRIDE 威胁类型定义，**结合第一阶段的接口分析和数据流分析结果**，分别识别各类威胁的存在性。
>
> 本阶段输入：
> - [`../stride_stage1/report.md`](../stride_stage1/report.md)（系统结构、接口分析、数据流分析）
> - [`../stride_stage1/dfd.dot`](../stride_stage1/dfd.dot)（系统级 DFD，数据流 F1–F9）
> - [`../stride_stage1/evidence.md`](../stride_stage1/evidence.md)（证据清单与工具记录）
>
> 本阶段对应课件第 107 页"威胁建模方法总流程"第 2 步"识别威胁（Determine and Rank Threats）"：识别各类威胁的存在性，并给出定性风险排序与风险概要；不包含应对方案（对应提纲"威胁应对"一节，属第三阶段）。

## 1. 威胁识别方法

按课件第 106 页 STRIDE 定义（S→Authentication、T→Integrity、R→Non-repudiation、I→Confidentiality、D→Availability、E→Authorization），每条威胁按下述方式定位，**均不脱离第一阶段的产出**：

- **锚定数据流**：每条威胁标注其来源数据流编号（F1–F9，见 dfd.dot 与 stage1 报告第 3 节）和所处信任边界；
- **锚定接口**：每条威胁标注其依赖的 Manifest 组件声明或反编译代码位置（文件:行号）；
- **区分证据状态**：直接证据（Manifest 属性 / 反编译代码可见）、推断（由代码结构归纳）、待验证（需动态观察确认）。凡 stage1 中标注"待验证"的流，其上的威胁同样保持该标注。

威胁所涉外部攻击者角色与 stage1 接口表中的外部实体一一对应：设备上的**其他应用**（对应 F2 的"其他 Android 应用/系统路由方"）、**网络路径上的攻击者**（对应 F3–F7 的各类网络服务流）、**用户侧诱导者**（对应 F1/F8）。

## 2. STRIDE 威胁汇总表

| 编号 | 类别 | 威胁描述 | 针对安全特性 | 关联数据流/接口 | 主要证据 | 证据状态 |
|---|---|---|---|---|---|---|
| S1 | 假冒身份 | 恶意应用伪造第三方登录/支付回调，冒充微信/QQ/支付宝向应用注入授权结果 | Authentication | F8；`WXEntryActivity`/`WXPayEntryActivity`（activity-alias，`exported="true"`，Manifest L123–132）；QQ `AuthActivity`（L114–119）；`tencent100261563`（L119）/`wx0e84b03479970203`（L128）scheme | Manifest 声明直接证据 | 直接（回调验签逻辑待验证） |
| S2 | 假冒身份 | 利用 `uting://open`、`xmtrace://open`、`itingwelcom://open` 深链拉起官方界面仿冒钓鱼入口 | Authentication | F1/F2；Manifest L60、L102、L109；DownloadService.java L153（应用对外发出 `iting://open`） | Manifest 与代码直接证据 | 直接 |
| S3 | 假冒身份 | 明文/可切换环境配置使网络攻击者可假冒业务服务器 | Authentication | F3/F4；`usesCleartextTraffic="true"`（Manifest L32）；configurecenter/f.java L39；LoginUrlConstants.java L8–9 | Manifest 与代码直接证据 | 直接 |
| T1 | 篡改 | 登录/Passport 路由可被运行时改写，凭据交换过程可被中间人篡改 | Integrity | F3；LoginUrlConstants.java L23–28、L39（`setPassportAddressHost`、`chooseEnvironmentUrl`） | 反编译代码直接证据 | 直接 |
| T2 | 篡改 | 下载内容在明文 HTTP 传输或重定向过程中被篡改，且无完整性校验证据 | Integrity | F5；DownloadService.java L456–459（GET）、L464（跟随重定向）、L471（Range 续传） | 反编译代码直接证据 | 直接（是否上游校验哈希待验证） |
| T3 | 篡改 | 恶意应用经导出 Provider 直接写入/删除应用共享数据，或注入畸形数据 | Integrity | F2；`TingSharedDataContentProvider` `exported="true"`（Manifest L134）及其 insert/update/delete（TingSharedDataContentProvider.java L19/L54/L70） | Manifest 与代码直接证据 | 直接 |
| R1 | 抵赖 | 客户端本地操作日志/统计可被清除或过滤，操作无法追溯 | Non-repudiation | F7；`UploadService`（xmlogmanager/uploadlog/UploadService.java L10）、Mermaid/XDCS/Bugly 端点线索 | 组件与端点直接证据；本地存储完整性控制未观察到 | 直接+待验证 |
| R2 | 抵赖 | 支付/授权结果依赖客户端回调，回调无客户端可验证的来源证明 | Non-repudiation | F8；`PayResultActivity`/`AlipayResultActivity`（Manifest L283/L288）、`WXPayEntryActivity`（L131–132） | 组件声明直接证据；回调验签待验证 | 推断+待验证 |
| I1 | 信息泄露 | 任意应用经导出 Provider 读取曲目/下载数据表与专辑数据 | Confidentiality | F2；`TrackContentProvider` `exported="true"`（Manifest L133），query 返回 `select * from newtrack`（TrackContentProvider.java L28–38）；`TingSharedDataContentProvider`（L134） | Manifest 与代码直接证据 | 直接（表内容待运行验证） |
| I2 | 信息泄露 | 明文 HTTP 流量可被网络观察者截获（业务配置、游戏页 URL 等） | Confidentiality | F4/F5；Manifest L32；configurecenter/f.java L39（`http://mobile.ximalaya.com/`）；DownloadService.java L162（`http://game.ximalaya.com/...`） | 代码直接证据 | 直接（实际运行环境选择待验证） |
| I3 | 信息泄露 | 设备标识、位置、日历等敏感权限与广告/统计 SDK 组合形成数据外泄面 | Confidentiality | F7；READ/WRITE_CALENDAR、READ_PHONE_STATE、定位权限（Manifest L8/L15、L19/L22、L26–27）；`UMENG_APPKEY`/`TRACKING_IO_APPKEY`/`APPS_FLYER_APPKEY`（Manifest L40–42） | Manifest 直接证据 | 声明证据（实际采集字段待验证） |
| I4 | 信息泄露 | 外部应用拉起 `WebActivity` 加载任意 `extra_url`，在应用 WebView 上下文中获取用户会话内容 | Confidentiality | F2；`WebActivity` `exported="true"`（Manifest L73）；WebActivity.java L34/L37（读取 `extra_url`） | Manifest 与代码直接证据 | 直接（会话token传递方式待验证） |
| D1 | 拒绝服务 | 任意应用发送播放控制广播，反复触发播放/暂停/切歌，干扰播放并耗尽电量 | Availability | F2/F6；`PlayerReceiver`/`WireControlReceiver` `exported="true"`（Manifest L80/L89）及控制 action（L82–86、L91） | Manifest 与代码直接证据 | 直接 |
| D2 | 拒绝服务 | 外部应用高频查询导出 Provider，占用主进程与数据库资源 | Availability | F2；`TrackContentProvider`/`OppoSpeechControllerProvider`（Manifest L133/L135） | Manifest 直接证据；无限流机制的证据 | 直接+待验证 |
| D3 | 拒绝服务 | 诱导应用内下载任务反复写盘 `/files/update`，消耗存储与流量 | Availability | F5；DownloadService.java L517（保存路径）、L550（RandomAccessFile 写入） | 代码直接证据；触发路径需经应用内组件（`DownloadService` 未导出，Manifest L94） | 推断 |
| E1 | 提升权限 | 被篡改的下载内容（如 APK 包）配合 `REQUEST_INSTALL_PACKAGES` 完成静默安装诱导 | Authorization | F5；Manifest L12/L20（`REQUEST_INSTALL_PACKAGES`）；DownloadService.java L96/L106（`isAutoNotifyInstall`） | 权限与代码直接证据 | 推断（安装链路待验证） |
| E2 | 提升权限 | 外部应用经导出组件以喜马拉雅 UID 执行内部操作，绕过沙箱隔离获得内部接口访问权 | Authorization | F2；`WebActivity`/`SsoAuthorizeActivity`/三个 Provider（Manifest L73/L133–135/L142） | Manifest 直接证据 | 直接 |
| E3 | 提升权限 | 热补丁通道若被篡改，补丁代码在应用权限内执行，形成代码执行提权 | Authorization | F5/F7；`XMPatchService`（`:patch` 进程，Manifest L235） | 组件声明直接证据 | 推断（补丁来源校验机制未在本次范围确认） |

### 2.1 风险概要与威胁定性排序

课件第 107 页第 2 步标题为 "Determine and **Rank** Threats"，第 109 页提纲在"分析概要"下亦列有"风险概要"。据此给出定性排序（不做打分式评级）。

**风险概要**：喜马拉雅极速版客户端的攻击面集中在两处：（1）Manifest 导出组件构成的设备内接口面（F2 一条流即挂接 8 条威胁：S1/S2/T3/I1/I4/D1/D2/E2）；（2）明文与可切换环境的网络通道（F3/F4/F5，涉及 S3/T1/T2/I2）。无特殊前提即可触发的威胁包括导出 Provider 整表读取（I1）、播放控制广播轰炸（D1）与第三方回调入口暴露（S1）；风险最高的组合链是 T2→E1：下载内容可篡改叠加 `REQUEST_INSTALL_PACKAGES` 权限，可能将网络层篡改跃迁为设备级应用安装。

排序依据三因素：① 入口可达前提（零前提 / 需网络位置 / 需应用内链路 / 需用户交互）；② 影响上限（用户敏感数据与账号支付 > 本机数据与功能体验 > 追溯与取证）；③ 关键证据强度（直接 > 推断）。待验证环节在依据中注明，不作为降级理由，仅在证据整体为推断时降档。

| 等级 | 威胁 | 排序依据摘要 |
|---|---|---|
| 高 | I1 | 零前提：任意应用可直接 `query` 整表（L28–38 直接证据）；影响为用户收听/下载数据外泄 |
| 高 | D1 | 零前提：任意应用可发广播（L80–93 直接证据）；直接影响核心播放功能与电量 |
| 高 | S1 | 回调入口公开可达且部分 scheme 带 BROWSABLE（L114–132 直接证据）；影响上限为账号/支付信任链（验签待验证） |
| 高 | T2 | 仅需网络位置；GET+重定向+Range 无完整性校验证据（L456–550 直接证据）；影响为下载内容完整性 |
| 高 | I4 | 零前提拉起（L73 + L30–48 直接证据）；最坏影响为 WebView 上下文会话泄露（JS 桥/凭据待验证） |
| 中 | S2 | 需用户交互点击深链；钓鱼影响取决于页面路由参数处理 |
| 中 | S3 | 需中间人网络位置；影响配置/业务通道（Passport 默认 HTTPS） |
| 中 | T1 | 传递性前提：依赖 S3 配置通道被控；影响登录路由 |
| 中 | T3 | 零前提但影响限于本机共享数据完整性 |
| 中 | I2 | 需网络位置；实际明文请求范围待验证 |
| 中 | I3 | 外泄面存在（声明证据）；实际采集待验证 |
| 中 | D2 | 零前提但强度低，取决于查询频率与表大小 |
| 中 | E1 | 影响大（设备级安装）但链条长：依赖 T2 成立且安装链路未还原 |
| 中 | E2 | 结构性可达（直接证据）；越权后果取决于各组件校验 |
| 低 | R1 | 需本地访问；影响限于操作追溯性 |
| 低 | R2 | SDK 通常内置校验（本报告不断言缺失）；争议场景才显现 |
| 低 | D3 | 触发需经应用内调用链（`DownloadService` 未导出）；影响为存储/流量消耗 |
| 低 | E3 | 多级推断：补丁机制细节与校验均未确认，列入待验证清单 |

## 3. 分类别分析

### 3.1 假冒身份（Spoofing）

**S1：伪造第三方 OAuth/支付回调**
- **关联数据流**：F8（客户端 ↔ OAuth/支付/分享应用和服务，虚线推断流）。
- **场景**：Manifest L123 将 `WXEntryActivity` 以 activity-alias（`exported="true"`）形式指向 L122 的非导出回调实现 `XMWXEntryActivity`；L131–132 将两个 `WXPayEntryActivity` alias 同样声明为 `exported="true"`，其目标 `XMWXPayEntryActivity`（L124–130）注册了 `wx0e84b03479970203` scheme 的 VIEW filter；此外 QQ 回调 `com.tencent.tauth.AuthActivity`（L114–119）带 `BROWSABLE` 的 `tencent100261563` scheme，带 intent-filter 的组件默认对外导出。设备上的任意应用（scheme filter 亦可由带 BROWSABLE 的场景经浏览器间接触发）可构造 VIEW Intent 携带上述 scheme 或直接启动这些回调入口，冒充微信/QQ/支付客户端投递伪造的授权码/支付结果，使应用按"用户已授权/已支付"处理后续逻辑。
- **证据**：Manifest L114–119、L122–132（直接）。应用内部对回调的签名/token 校验逻辑存在于反编译代码中，但本次未逐方法核验（待验证）。
- **前提与限制**：需要回调处理逻辑对伪造 Intent 缺乏校验才可成立；当前仅证明"回调入口对外可达"，不证明攻击必然成功。

**S2：深链仿冒与钓鱼入口**
- **关联数据流**：F1（用户↔UI）、F2（外部 Intent 入口）。
- **场景**：`MainActivity` 注册 `uting://open` 且包含 `BROWSABLE`（Manifest L58–63，scheme 行为 L60），意味着浏览器网页即可触发该深链；`WelComeActivity` 注册 `xmtrace://open`（L102，含 `DEFAULT`/`APP_BROWSER` category）与 `itingwelcom://open`（L109）。任意应用或网页可通过这些深链拉起指定页面，构造与官方界面一致的钓鱼流程，诱导用户输入账号或触发跳转。另注意 `DownloadService.goToGameDetailAction` 对外发出 `Uri.parse("iting://open")` 的隐式 VIEW Intent（DownloadService.java L153），而本 APK 并未注册 `iting` scheme——该路由预期由其他应用（如主版喜马拉雅）解析，跨应用深链路由本身即处于信任边界之外，属待验证的跨边界行为。
- **证据**：Manifest L58–63、L102、L109、DownloadService.java L151–166（直接）。
- **前提与限制**：深链参数到页面的具体映射未逐条还原；钓鱼效果取决于页面路由对 `extra_url` 类参数的处理。

**S3：假冒业务/账号服务器（中间人假扮服务端）**
- **关联数据流**：F3（Passport 账号服务）、F4（业务服务）。
- **场景**：应用级 `usesCleartextTraffic="true"`（Manifest L32）；配置中心存在生产 HTTP 分支 `http://mobile.ximalaya.com/` 与测试分支 `http://mobile.test.ximalaya.com/`（configurecenter/f.java L39）；`LoginUrlConstants` 允许运行时替换 Passport host（见 T1）。网络路径上的攻击者可对明文流量进行响应，假冒服务端身份。
- **证据**：Manifest L32、configurecenter/f.java L39、network-security-config.decoded.xml（仅 debug-overrides 允许用户证书，未观察到对 release 明文的限制）。Passport 默认 host 本身为 HTTPS（LoginUrlConstants.java L8–9），故本威胁不涉及默认登录通道的初始部署形态。
- **前提与限制**：本威胁针对的是配置/业务通道的 HTTP 分支；运行时实际使用哪个环境待抓包验证。

### 3.2 篡改（Tampering）

**T1：登录路由运行时可被改写**
- **关联数据流**：F3（客户端 ↔ Passport，登录凭据/token 流）。
- **场景**：`LoginUrlConstants` 提供 public 静态方法 `setPassportAddressHost`/`setNetAddressHost`（L23–28）并经 `chooseEnvironmentUrl`（L39）按环境 ID 改写 URL host。若配置下发通道（HTTP 配置请求）被中间人控制，攻击者可影响后续登录/短信/第三方授权请求的目标 host，把凭据交换过程重定向到攻击者服务器。
- **证据**：LoginUrlConstants.java L23–39（直接）；配置通道为明文 HTTP 见 3.1 S3 证据。
- **前提与限制**：改写入口需要应用内调用链或被篡改的配置数据触发；"配置下发可被中间人注入"基于通道明文的推断，未动态验证。

**T2：下载内容被篡改（含重定向）**
- **关联数据流**：F5（下载组件 → URL 指定远端 → 本地文件），该流为 stage1 中静态证据最强的流之一。
- **场景**：`DownloadService.b()` 以 `HttpURLConnection` 对调用方传入的 `downloadUrl` 直接 GET（L456–459），`setInstanceFollowRedirects(true)`（L464），支持 `Range` 续传（L471），并以 `RandomAccessFile` 写入本地（L550）。反编译代码中未观察到对响应体做哈希/签名校验。若 URL 为 HTTP 或 HTTPS 证书校验被绕过，中间人可替换文件字节；下载完成后文件供产品功能或其他组件使用，完整性被破坏。
- **证据**：DownloadService.java L456–459、L464、L471、L487（Content-Range）、L517、L550（直接）。
- **前提与限制**：本次未遍历所有调用方以确认是否存在下载后校验（如 APK 安装前签名校验），标注待验证；URL 实际 scheme 由上游调用决定（stage1 F5 已说明）。

**T3：导出 Provider 数据被写入/删除**
- **关联数据流**：F2（外部应用 ↔ Provider 接口）。
- **场景**：`TingSharedDataContentProvider`（Manifest L134，`exported="true"`）实现 insert/update/delete（TingSharedDataContentProvider.java L19/L54/L70），insert 直接 `new Gson().fromJson(contentValues.get("album"), Album.class)`。任意应用可写入伪造或畸形 Album JSON、删除既有条目，破坏应用内共享数据的完整性，畸形数据亦可能影响后续解析。
- **证据**：Manifest L134；TingSharedDataContentProvider.java L19/L31/L54/L70（直接）。
- **前提与限制**：Provider 内是否检查调用方包名未在节选中观察到；写坏数据造成的下游影响范围未运行验证。

### 3.3 抵赖（Repudiation）

**R1：本地操作日志可被清除/过滤**
- **关联数据流**：F7（客户端 ↔ 统计/诊断服务）。
- **场景**：应用集成日志上传组件 `UploadService`（xmlogmanager/uploadlog/UploadService.java L10）与 Mermaid/XDCS/Bugly 等上报端点（stage1 2.1 节）。用户播放、下载、登录等操作在本地留有日志/统计记录；若这些记录未签名或未受完整性保护（本次未观察到相关机制），设备持有者或恶意应用可删除/篡改本地记录后再触发上传，使服务端看到的记录与真实操作不一致，操作无法追溯。课件第 106 页将"Hook 日志记录进行过滤，或清除系统日志"列为抵类示例，此处对应客户端侧同类风险。
- **证据**：UploadService.java L10、stage1 接口表"统计、日志与崩溃上报"行（直接）；本地日志完整性控制未观察到（待验证）。
- **前提与限制**：日志文件具体位置与保护机制未还原；服务端留存策略不可从 APK 判断，不做断言。

**R2：支付/授权回调来源不可自证**
- **关联数据流**：F8（客户端 ↔ 第三方支付/授权）。
- **场景**：支付/授权结果经客户端回调组件进入应用（`com.alipay.sdk.app.PayResultActivity`/`AlipayResultActivity`，Manifest L283/L288；`WXPayEntryActivity`，L131–132）。若客户端不验证回调来源（签名/签名级 permission），用户或恶意应用可主张"回调非我发起/非真实结果"，在交易争议中双方均可否认。
- **证据**：Manifest L265–266、L283、L288、L131–132（组件声明直接）；回调验签实现待验证（推断）。
- **前提与限制**：支付宝/微信 SDK 通常内置校验，本条识别的是"客户端侧来源不可自证"这一结构特征，不断言 SDK 缺失校验。

### 3.4 信息泄露（Information Disclosure）

**I1：导出 Provider 泄露曲目/下载记录与专辑数据**
- **关联数据流**：F2（外部应用 ↔ ContentProvider URI）。
- **场景**：`TrackContentProvider`（Manifest L133，`exported="true"`，authority `com.ximalaya.ting.lite.host.util.TrackContentProvider`）的 query 不检查调用方，直接 `rawQuery("select * from newtrack", null)` 返回整表（TrackContentProvider.java L28–38）；`TingSharedDataContentProvider` 的 query 同样返回缓存的 Album 对象（TingSharedDataContentProvider.java L31–37）。设备上任意应用无需权限即可枚举 authority 查询，获取用户收听/下载相关记录与专辑缓存数据。
- **证据**：Manifest L133–134；TrackContentProvider.java L28–38、L49–57（insert 直接抛 IllegalArgumentException，仅读接口开放）（直接）。
- **前提与限制**：表内容语义（是否含用户标识）需运行验证；Android 11+ package visibility 可能影响恶意应用发现 authority，不影响已知晓 authority 的调用。

**I2：明文 HTTP 流量可被网络观察者截获**
- **关联数据流**：F4（业务请求）、F5（下载请求）。
- **场景**：除 S3 所列明文配置分支外，`goToGameDetailAction` 硬编码 `http://game.ximalaya.com/games-operation/v1/games/detail/id/<game_id>`（DownloadService.java L162）并放入 `extra_url` 打开页面；下载器按调用方 URL 发起请求（F5）。同网段攻击者可观察这些明文请求的 URL、参数与响应内容。
- **证据**：DownloadService.java L162、L456–459；Manifest L32（直接）。
- **前提与限制**：`usesCleartextTraffic="true"` 表明平台允许明文，不等于"已观察到某次明文传输"（stage1 已强调）；哪些请求最终走 HTTP 需抓包确认。

**I3：敏感权限与第三方统计 SDK 形成的数据外泄面**
- **关联数据流**：F7（客户端 ↔ 广告/统计/诊断服务）、F2（Android 权限 API）。
- **场景**：Manifest 申请 READ/WRITE_CALENDAR（L26–27）、READ_PHONE_STATE（L8/L15）、ACCESS_COARSE/FINE_LOCATION（L19/L22）、WRITE_EXTERNAL_STORAGE（L17）等敏感权限；同时内置友盟/TrackingIO/AppsFlyer 等 SDK 并在 Manifest 明文携带 AppKey（L40–42）。若运行时确有采集，设备标识、位置、日历等个人数据将流向第三方统计服务。
- **证据**：Manifest L8–29、L40–42（声明直接）。
- **前提与限制**：权限声明不等于实际采集（stage1 已强调）；实际采集字段、开关与传输目标需动态抓包验证，此处仅识别"外泄面存在"。

**I4：`WebActivity` 任意 URL 加载与会话上下文泄露**
- **关联数据流**：F2（外部 Intent → ports → 页面路由）。
- **场景**：`WebActivity` 为 `exported="true"`（Manifest L73），其 onCreate 从 Intent/Bundle 读取 `extra_url` 加载（WebActivity.java L30–48）。恶意应用可传入攻击者控制的 URL，使页面在应用 WebView 上下文中运行；若页面可访问应用注入的 JS 桥或随请求携带的会话凭据，用户会话内容可被泄露给攻击者站点。
- **证据**：Manifest L73；WebActivity.java L34/L37/L48（直接）。
- **前提与限制**：WebView 是否注入 JS 桥、`loadUrl` 前是否做 host 白名单校验，节选中未观察到（待验证）；"会话内容可被读取"是基于结构的最坏情形描述，不作为已验证事实。

### 3.5 拒绝服务（Denial of Service）

**D1：播放控制广播轰炸**
- **关联数据流**：F2（外部应用 → 播放控制 Receiver）、F6（播放器进程）。
- **场景**：`PlayerReceiver` 与 `WireControlReceiver` 均 `exported="true"` 且运行于 `:player` 进程（Manifest L80/L89），分别监听 `ACTION_CONTROL_START_PAUSE_MAIN`、`ACTION_CONTROL_PLAY_PRE_MAIN`、`ACTION_CONTROL_PLAY_NEXT_MAIN`、`ACTION_CLOSE_MAIN`、`ACTION_CONTROL_RELEASE_SERVICE`（L82–86）与 `MEDIA_BUTTON`（L91）。`PlayerReceiver.onReceive` 在服务未连接时会先拉起并加载历史播放列表（PlayerReceiver.java L22–70）。任意应用可高频发送这些广播，反复暂停/切歌干扰用户，并使 `:player` 进程频繁唤醒、加载历史列表，造成电量与可用性损耗。
- **证据**：Manifest L80–93；PlayerReceiver.java L22–70（直接）。
- **前提与限制**：广播发送不需权限；持续滥用对系统资源的影响程度未量化。

**D2：导出 Provider 高频查询**
- **关联数据流**：F2。
- **场景**：`TrackContentProvider`、`OppoSpeechControllerProvider` 对外可达（Manifest L133/L135）。query 无调用方鉴权（I1），亦未观察到限流/节流；外部应用可用循环查询占用主进程数据库句柄与 CPU。
- **证据**：Manifest L133/L135；TrackContentProvider.java L28–38（直接）。
- **前提与限制**：单次查询成本低，实际危害取决于查询频率与表大小；标注为低强度可用性威胁。

**D3：下载任务写盘消耗（推断）**
- **关联数据流**：F5（下载组件 → 本地文件）。
- **场景**：下载实现将文件写入 `<path>/files/update` 并以临时文件方式落盘（DownloadService.java L517/L550）。若应用内某入口被外部输入驱动（如经 F2 页面路由传入下载参数），可诱导重复下载大文件占用存储与流量。
- **证据**：DownloadService.java L517、L550（写盘直接）；`DownloadService` 未声明 exported 且无 intent-filter（Manifest L94），按 Android 组件默认规则不对导出，触发需经应用内调用链。
- **前提与限制**：触发路径为推断；下载任务是否去重/限额未观察到。与 T2 不同，本条针对可用性而非完整性。

### 3.6 提升权限（Elevation of Privilege）

**E1：下载内容 → 应用安装的权限跃迁**
- **关联数据流**：F5（下载流）。
- **场景**：应用持有 `REQUEST_INSTALL_PACKAGES`（Manifest L12/L20），下载任务携带 `isAutoNotifyInstall` 标志（DownloadService.java L96/L106，与广告配置 `appad` 分支相关）。结合 T2（下载内容可被篡改且未见完整性校验），若被篡改内容为 APK 且触发安装通知，攻击者可将影响从"替换一个文件"提升为"诱导安装任意应用"，即从网络层篡改跃迁到设备级软件安装权限。
- **证据**：Manifest L12/L20；DownloadService.java L96/L106/L162（游戏下载跳转链路）（直接+推断）。
- **前提与限制**：安装前是否执行包签名/来源校验未确认；`isAutoNotifyInstall` 的完整链路（通知→安装）未逐行还原，整条为推断性威胁，但每一环均有直接证据支撑其可能性。

**E2：导出组件作为权限跳板**
- **关联数据流**：F2（外部应用 → 导出组件）。
- **场景**：`WebActivity`（L73）、`SsoAuthorizeActivity`（L142）、三个 Provider（L133–135）以应用 UID 在进程内执行外部 Intent 指定的操作。外部应用自身无权直接读 `newtrack` 表或驱动 SSO 授权流程，但经这些导出接口可借用喜马拉雅的身份与权限完成操作，相当于绕过 Android 沙箱隔离获得内部接口访问权——组件级的权限提升。
- **证据**：Manifest L73/L133–135/L142（直接）；TrackContentProvider.java L28–38（无调用方校验，直接）。
- **前提与限制**：是否造成越权取决于各组件实现是否校验调用方；I1/T3 已覆盖数据面后果，本条强调权限结构本身。

**E3：热补丁通道的代码执行提权（推断）**
- **关联数据流**：F5/F7（网络 → 本地），`:patch` 进程。
- **场景**：Manifest 声明 `XMPatchService` 运行于独立 `:patch` 进程（L235），表明存在热补丁/动态加载能力。若补丁分发通道与 T2 同理缺乏完整性校验，攻击者经网络篡改补丁包后，补丁代码将以喜马拉雅的完整权限（含全部已授予权限）在应用内执行，等效于从"网络可控数据"提升为"应用内任意代码执行"。
- **证据**：Manifest L235（组件声明直接）；补丁下载来源与校验机制未在本次分析范围确认（推断+待验证）。
- **前提与限制**：此为基于组件声明的结构性威胁；不推断补丁框架具体实现，避免无证据断言。列出的目的在于将其纳入待验证清单。

## 4. 威胁—数据流覆盖核对

| 数据流（stage1） | 覆盖的威胁 |
|---|---|
| F1 用户↔UI | S2 |
| F2 外部应用/系统↔导出组件 | S1、S2、T3、I1、I4、D1、D2、E2 |
| F3 客户端↔Passport | S1、S3、T1 |
| F4 客户端↔业务服务 | S3、I2 |
| F5 下载流（远端→本地文件） | T2、I2、D3、E1、E3 |
| F6 播放流（UI/控制↔播放器↔CDN） | D1 |
| F7 广告/统计/诊断 | I3、R1、E3 |
| F8 第三方身份/支付/分享 | S1、R2 |
| F9 厂商推送 | （未识别出区别于 F2 通用组件风险的独立威胁；推送 Receiver 本身属 F2 面，如需可在后续迭代补充） |

九条数据流中八条挂接了至少一条威胁；F9 暂无独立威胁，符合 stage1 中该流全部环节均标注"待验证"的证据状态。

## 5. 证据补遗（本阶段新增精读）

以下为撰写本阶段时新精读并精确到行的证据，补充进证据链（工具与版本沿用 stage1 evidence.md，不再重复）：

| 证据点 | 位置 | 强度 |
|---|---|---|
| `DownloadService.onStartCommand` 处理 `actionName`/`downloadUrl`，`goToGameDetailAction` 构造 `iting://open` 与硬编码 `http://game.ximalaya.com/...` | `himalayas/apk解包_喜马拉雅极速版_v1.7.12.3/analysis/jadx_full/sources/com/ximalaya/ting/android/framework/service/DownloadService.java` L135–166 | 直接 |
| 下载执行：`new URL(aVar.url).openConnection()`、GET、跟随重定向、`Range`、`Content-Range`、`RandomAccessFile` 写 `.temp`、保存路径 `/files/update` | 同上 L456–459、L464、L471、L487、L517、L550 | 直接 |
| `isAutoNotifyInstall` 来自 Intent extra 与广告配置 | 同上 L96、L106 | 直接 |
| `TrackContentProvider.query` → `rawQuery("select * from newtrack")`，insert 抛异常 | `.../host/util/database/TrackContentProvider.java` L28–38、L49–57 | 直接 |
| `TingSharedDataContentProvider` query/insert/delete 以 Gson 反序列化 Album | `.../host/util/database/TingSharedDataContentProvider.java` L19/L31–37/L54/L70 | 直接 |
| `LoginUrlConstants` 默认 HTTPS host（L8–9）、`setPassportAddressHost`（L23）、`chooseEnvironmentUrl`（L39）、`loginByPsw` 等 URL builders（L101） | `.../loginservice/LoginUrlConstants.java` | 直接 |
| `WebActivity` 读取 `extra_url` 并放入 `loadUrl` | `.../host/activity/web/WebActivity.java` L30–48 | 直接 |
| `PlayerReceiver.onReceive` 处理播放控制 action、服务未连接时加载历史播放列表 | `.../opensdk/player/receive/PlayerReceiver.java` L22–70 | 直接 |
| 配置中心 HTTP 分支 `http://mobile.ximalaya.com/` / `http://mobile.test.ximalaya.com/` | `.../configurecenter/f.java` L39 | 直接 |
| 导出组件清单（WebActivity L73、PlayerReceiver L80、WireControlReceiver L89、DownloadService 未导出 L94、QQ 回调 L114–119、WX alias L123–132、Provider L133–135、SsoAuthorizeActivity L142、scheme L119/L128、XMPatchService L235） | `.../analysis/AndroidManifest.decoded.xml` 对应行 | 直接 |
| `usesCleartextTraffic="true"` + networkSecurityConfig；NSC 仅 `debug-overrides` 用户证书 | AndroidManifest.decoded.xml L32；`analysis/network-security-config.decoded.xml` | 直接 |
| 敏感权限与统计 SDK AppKey | AndroidManifest.decoded.xml L8–29、L40–42 | 直接（声明） |

## 6. 范围与待验证事项

- 本阶段覆盖课件第 107 页第 2 步"识别威胁（Determine and Rank Threats）"：识别存在性并给出定性排序与风险概要（2.1 节）；应对技术（第 108 页映射表）与高风险应对方案属第三阶段，不在此展开。
- 所有"待验证"项继承 stage1 第 4 节的五条动态核验清单；本阶段新增的待验证点包括：第三方回调验签逻辑（S1/R2）、下载后完整性校验（T2/E1）、WebView JS 桥与 URL 白名单（I4）、补丁来源校验（E3）。
- DEX 反编译存在 7 个方法错误（stage1 evidence.md），上述代码行均来自成功反编译的方法；混淆类名不影响本阶段引用的类。
