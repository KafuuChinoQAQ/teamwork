# 第四部分证据索引

分析对象为喜马拉雅极速版 Android v1.7.12.3。下列行号对应仓库中的解码 Manifest 或 JADX 输出。链接指向 main 分支，后续重新反编译可能改变行号。复核时可同时使用类名和关键字定位。

## 课程要求与编号

- [课程课件，第 105、107–109 页](https://github.com/KafuuChinoQAQ/teamwork/blob/main/himalayas/软件安全原理第12次课%20-%20第九章%20移动App的安全.pdf)
- [系统分析](https://github.com/KafuuChinoQAQ/teamwork/blob/main/himalayas/stride_stage1/report.md)
- [数据流图，第 83–91 行](https://github.com/KafuuChinoQAQ/teamwork/blob/main/himalayas/stride_stage1/dfd.dot#L83-L91)
- [威胁编号、评级与中低风险依据](https://github.com/KafuuChinoQAQ/teamwork/blob/main/himalayas/stride_stage2/threats.md)

第一阶段报告表格重复使用 F5。原图将下载标为 F5，将播放控制与音频传输标为 F6。第四部分沿用原图及第二阶段覆盖表。中低风险沿用前文评级，T3、E1、E3 补充核查实现。

## 高风险与组合风险的源码复核

| 编号 | 定位 | 可确认的行为 | 仍需核查 |
|---|---|---|---|
| I1 | [AndroidManifest.decoded.xml L133-L134](https://github.com/KafuuChinoQAQ/teamwork/blob/main/himalayas/apk解包_喜马拉雅极速版_v1.7.12.3/analysis/AndroidManifest.decoded.xml#L133-L134) | 两个数据提供者声明导出 | 实际调用者与共享需求 |
| I1 | [TrackContentProvider.java L28-L38](https://github.com/KafuuChinoQAQ/teamwork/blob/main/himalayas/apk解包_喜马拉雅极速版_v1.7.12.3/analysis/jadx_full/sources/com/ximalaya/ting/android/host/util/database/TrackContentProvider.java#L28-L38) | 查询 newtrack 全部列，异常时返回空值 | 字段实际取值及跨账号隔离 |
| D1 | [AndroidManifest.decoded.xml L80-L93](https://github.com/KafuuChinoQAQ/teamwork/blob/main/himalayas/apk解包_喜马拉雅极速版_v1.7.12.3/analysis/AndroidManifest.decoded.xml#L80-L93) | 两个接收器导出并运行于播放器进程 | 系统和第三方的合法调用需求 |
| D1 | [PlayerReceiver.java L22-L89](https://github.com/KafuuChinoQAQ/teamwork/blob/main/himalayas/apk解包_喜马拉雅极速版_v1.7.12.3/analysis/jadx_full/sources/com/ximalaya/ting/android/opensdk/player/receive/PlayerReceiver.java#L22-L89) | 按 action 分派播放控制 | 不同播放状态的响应与消耗 |
| D1 | [WireControlReceiver.java L1-L229](https://github.com/KafuuChinoQAQ/teamwork/blob/main/himalayas/apk解包_喜马拉雅极速版_v1.7.12.3/analysis/jadx_full/sources/com/ximalaya/ting/android/opensdk/player/receive/WireControlReceiver.java#L1-L229) | 检查 MEDIA_BUTTON 和按键事件 | 耳机、蓝牙及厂商兼容性 |
| S1 | [AndroidManifest.decoded.xml L114-L132](https://github.com/KafuuChinoQAQ/teamwork/blob/main/himalayas/apk解包_喜马拉雅极速版_v1.7.12.3/analysis/AndroidManifest.decoded.xml#L114-L132) | QQ 入口与微信回调别名 | 哪些平台在样本中可实际使用 |
| S1 | [XMWXEntryActivity.java L24-L109](https://github.com/KafuuChinoQAQ/teamwork/blob/main/himalayas/apk解包_喜马拉雅极速版_v1.7.12.3/analysis/jadx_full/sources/com/ximalaya/ting/android/wxcallback/wxsharelogin/XMWXEntryActivity.java#L24-L109) | SDK 接收 Intent，按 transaction 分支传递授权结果 | 一次性绑定及后端兑换 |
| S1 | [XMWXPayEntryActivity.java L24-L56](https://github.com/KafuuChinoQAQ/teamwork/blob/main/himalayas/apk解包_喜马拉雅极速版_v1.7.12.3/analysis/jadx_full/sources/com/ximalaya/ting/android/pay/wxpay/XMWXPayEntryActivity.java#L24-L56) | SDK 解析后判断类型和错误码 | 服务端查单及权益发放条件 |
| I4 | [AndroidManifest.decoded.xml L73](https://github.com/KafuuChinoQAQ/teamwork/blob/main/himalayas/apk解包_喜马拉雅极速版_v1.7.12.3/analysis/AndroidManifest.decoded.xml#L73) | WebActivity 导出 | 外部业务是否需要直达 |
| I4 | [WebActivity.java L30-L52](https://github.com/KafuuChinoQAQ/teamwork/blob/main/himalayas/apk解包_喜马拉雅极速版_v1.7.12.3/analysis/jadx_full/sources/com/ximalaya/ting/android/host/activity/web/WebActivity.java#L30-L52) | 接收两种形式的 extra_url，并构造 Fragment 参数 | 最终导航、原生桥和 Cookie 策略 |
| T2 | [DownloadService.java L456-L550](https://github.com/KafuuChinoQAQ/teamwork/blob/main/himalayas/apk解包_喜马拉雅极速版_v1.7.12.3/analysis/jadx_full/sources/com/ximalaya/ting/android/framework/service/DownloadService.java#L456-L550) | GET、重定向、续传与临时文件写入 | 实际 URL、资源版本及上游可信摘要 |
| E1 | [DownloadService.java L96-L126](https://github.com/KafuuChinoQAQ/teamwork/blob/main/himalayas/apk解包_喜马拉雅极速版_v1.7.12.3/analysis/jadx_full/sources/com/ximalaya/ting/android/framework/service/DownloadService.java#L96-L126) | 广告配置和 Intent 参数影响安装提示标志 | 运行时配置与调用方 |
| E1 | [DownloadService.java L1046](https://github.com/KafuuChinoQAQ/teamwork/blob/main/himalayas/apk解包_喜马拉雅极速版_v1.7.12.3/analysis/jadx_full/sources/com/ximalaya/ting/android/framework/service/DownloadService.java#L1046) | 存在改名为 APK 的代码分支 | 该分支的实际触发条件 |
| E1 | [DownloadService.java L1192-L1226](https://github.com/KafuuChinoQAQ/teamwork/blob/main/himalayas/apk解包_喜马拉雅极速版_v1.7.12.3/analysis/jadx_full/sources/com/ximalaya/ting/android/framework/service/DownloadService.java#L1192-L1226) | 构造文件 URI、条件打开请求及通知点击入口 | 系统处理结果与用户确认过程 |
| I1 | [downloadservice/a/d.java L23-L35](https://github.com/KafuuChinoQAQ/teamwork/blob/main/himalayas/apk解包_喜马拉雅极速版_v1.7.12.3/analysis/jadx_full/sources/com/ximalaya/ting/android/downloadservice/a/d.java#L23-L35) | newtrack 建表字段含下载路径及播放时间 | 字段实际填充率及 uid 语义 |
| T3 | [host/util/database/TingSharedDataContentProvider.java L19-L82](https://github.com/KafuuChinoQAQ/teamwork/blob/main/himalayas/apk解包_喜马拉雅极速版_v1.7.12.3/analysis/jadx_full/sources/com/ximalaya/ting/android/host/util/database/TingSharedDataContentProvider.java#L19-L82) | update 返回 0，新增和删除各自委托处理 | 写入前后的真实数据变化 |
| S1 | [wxcallback/wxsharelogin/c.java L22-L50](https://github.com/KafuuChinoQAQ/teamwork/blob/main/himalayas/apk解包_喜马拉雅极速版_v1.7.12.3/analysis/jadx_full/sources/com/ximalaya/ting/android/wxcallback/wxsharelogin/c.java#L22-L50) | 按键移除监听器后分发 | 后端一次性绑定和幂等控制 |
| T2 | [framework/service/DownloadService.java L81-L126](https://github.com/KafuuChinoQAQ/teamwork/blob/main/himalayas/apk解包_喜马拉雅极速版_v1.7.12.3/analysis/jadx_full/sources/com/ximalaya/ting/android/framework/service/DownloadService.java#L81-L126) | 广告与直接任务两路取址 | 上游签名清单及全部调用方 |
| I4 | [host/fragment/web/nativeweb/NativeHybridFragment.java L317-L327](https://github.com/KafuuChinoQAQ/teamwork/blob/main/himalayas/apk解包_喜马拉雅极速版_v1.7.12.3/analysis/jadx_full/sources/com/ximalaya/ting/android/host/fragment/web/nativeweb/NativeHybridFragment.java#L317-L327) | 字符串分类与外部标志 | 最终跳转是否再次校验 |
| I4 | [host/fragment/web/nativeweb/NativeHybridFragment.java L407-L437](https://github.com/KafuuChinoQAQ/teamwork/blob/main/himalayas/apk解包_喜马拉雅极速版_v1.7.12.3/analysis/jadx_full/sources/com/ximalaya/ting/android/host/fragment/web/nativeweb/NativeHybridFragment.java#L407-L437) | 脚本、文件访问及两个原生桥注册分支 | 桥内部鉴权和来源限制 |
| E3 | [patch/XMPatchService.java L99-L108](https://github.com/KafuuChinoQAQ/teamwork/blob/main/himalayas/apk解包_喜马拉雅极速版_v1.7.12.3/analysis/jadx_full/sources/com/ximalaya/ting/android/patch/XMPatchService.java#L99-L108) | 调用补丁目录检查 | 加载前最终核验 |
| E3 | [patch/XMPatchService.java L277-L294](https://github.com/KafuuChinoQAQ/teamwork/blob/main/himalayas/apk解包_喜马拉雅极速版_v1.7.12.3/analysis/jadx_full/sources/com/ximalaya/ting/android/patch/XMPatchService.java#L277-L294) | DEX 的 MD5 比较 | 预期值是否有可信签名 |
| E3 | [patch/model/XMPatchInfo.java L348-L369](https://github.com/KafuuChinoQAQ/teamwork/blob/main/himalayas/apk解包_喜马拉雅极速版_v1.7.12.3/analysis/jadx_full/sources/com/ximalaya/ting/android/patch/model/XMPatchInfo.java#L348-L369) | 版本与 DEX 大小检查 | 发布者签名及回退策略 |

## 复测记录模板

每个用例使用独立测试数据，分别记录允许和拒绝两类结果。未执行时保留“待测”，不可据此下调评级。

| 威胁与用例 | 样本及系统版本 | 调用方或账号 | 预期 | 实际 | 证据位置 | 结论 |
|---|---|---|---|---|---|---|
| I1 普通应用读取测试曲目 | 待填 | 非授权应用 | 无可读记录 | 待测 | 待填 | 待定 |
