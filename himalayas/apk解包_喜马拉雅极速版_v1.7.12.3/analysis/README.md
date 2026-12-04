# APK 解包与静态分析产物

父目录保存 APK 的完整 ZIP 条目解包。本目录保存后续生成的分析文件：

- `AndroidManifest.decoded.xml`：Androguard 解码的二进制 Manifest。
- `resources.txt`：Androguard 导出的资源表文本。
- `network-security-config.decoded.xml`：从 APK 的 `res/xml/d.xml` 解码的网络安全配置。
- `jadx_full/`：JADX 1.5.7 的完整反编译输出，包含 sources/resources；JADX 报告 7 个方法未成功反编译，相关伪代码须谨慎使用。
- `jadx_partial/`：第一次安静模式反编译的中间产物，未作为报告证据来源；请优先查看 `jadx_full/`。

本次只做静态分析，未安装或运行 APK。解包目录本身约 173 MB（含反编译产物）；所有 APK 原始条目、Manifest/资源解码和 Java 反编译输出均保存在 `himalayas/` 下。DFD 源文件另在 `himalayas/stride_stage1/dfd.dot`，没有生成位图图表。

详细说明：

- [解包成果总览](解包成果总览.md)
- [Manifest 与 Android 组件详解](Manifest与Android组件详解.md)
- [DEX、资源与原生库详解](DEX资源与原生库详解.md)
- [APK 条目完整清单](apk条目清单.csv)
- [解包流程与工具记录](解包流程与工具记录.md)
