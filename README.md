# kmp-markitdown
<div align="center">

[![Kotlin](https://img.shields.io/badge/Kotlin-Multiplatform-7F52FF?logo=kotlin&logoColor=white)](https://kotlinlang.org/docs/multiplatform.html)
[![Compose](https://img.shields.io/badge/Jetpack-Compose-4285F4?logo=jetpackcompose&logoColor=white)](https://developer.android.com/develop/ui/compose)
</div>

基于 Kotlin Multiplatform + Compose Multiplatform 构建的桌面端文档转 Markdown 工具，借助 [markitdown-java](https://github.com/nexius-dev/markitdown-java) 引擎，支持将多种常见文档格式批量转换为 Markdown。

## 技术栈

| 组件 | 版本 |
|------|------|
| Kotlin | 2.3.20 |
| Compose Multiplatform | 1.10.3 |
| Compose Hot Reload | 1.0.0 |
| Material3 | 1.10.0-alpha05 |
| kotlinx-coroutines | 1.10.2 |

## 功能特性

- **多格式支持**：PDF、Word（DOCX/DOC）、PPT（PPTX/PPT）、Excel（XLSX/XLS）、HTML、TXT、图片、ZIP
- **批量转换**：支持同时选择多个文件，一键批量处理
- **灵活选项**：
  - 是否包含图片
  - 是否包含表格
  - 是否启用 OCR
  - PDF 密码支持
- **原生打包**：支持生成 DMG（macOS）、MSI（Windows）、DEB（Linux）安装包
- **开发热重载**：集成 Compose Hot Reload，提升开发体验

## 快速开始

### 环境要求

- JDK 17+

### 依赖
``
implementation("com.markitdown:markitdown-java:1.0.0-SNAPSHOT")
``
项目依赖了第三方包[markitdown](https://github.com/DuanYan007/markitdown)，
请通过mvn clean install命令install到本地maven仓库,项目将通过mavenLocal的方式引入依赖

### 运行

```bash
./gradlew :composeApp:
```
### 开发模式（热重载）

```bash
./gradlew :composeApp:runHot
```

### 打包
```bash
## 生成对应平台的安装包（DMG / MSI / DEB）
./gradlew :composeApp:packageDistributionForCurrentOS
```

## 项目结构
```tree
kmp-markitdown/
├── composeApp/ # 主应用程序模块
│ └── src/jvmMain/kotlin/
│ └── com/nexius/markitdown/ 
│ ├── main.kt # 程序入口
│ ├── App.kt # 根 Compose 组件
│ ├── Doc2MdPage.kt # 主界面面板
│ ├── FileSelectionArea.kt # 文件选择组件
│ ├── MarkitdownEngineFactory.kt # 转换引擎工厂
│ └── ConvertSettings.kt # 转换配置数据类
├── gradle/
│ └── libs.versions.toml # 版本目录
├── build.gradle.kts # 根项目构建配置
└── settings.gradle.kts # 项目设置
```

## 核心模块说明

- **`MarkitdownEngineFactory`**：注册并管理所有文档转换器（PDF、Word、PPT、Excel、HTML、图片等），并负责将 UI 配置映射为引擎选项。
- **`Doc2MdPage`**：主界面，包含文件选择、转换选项、执行按钮和实时日志输出。
- **`FileSelectionArea`**：基于 AWT `FileDialog` 的多文件选择组件，展示已选文件列表。

