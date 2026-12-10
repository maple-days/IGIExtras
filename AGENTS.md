> 本文件是该仓库的说明文档：正文在这里，README.md 只保留统一开头与指向这里的链接。

# IGIExtras

给 [InGameInfoXML](https://github.com/Lunatrius/InGame-Info-XML) 增加几个自定义标签的小附属。

纯客户端，不 mixin，只走 InGameInfoXML 自己的扩展点（`ValueRegistry` / `TagRegistry`）。

## 它加了什么

### 元素（Value）

| 标签 | 行为 |
|---|---|
| `<hideif>` | 条件为真 → 隐藏内容 |
| `<showif>` | 条件为真 → 显示内容（**默认隐藏**） |
| `<trim>` | 把内容截断到指定字符数 |
| `<lengthof>` | 输出内容的字符数 |

### 变量（Tag）

| 变量 | 含义 |
|---|---|
| `<var>inchat</var>` | 聊天界面是否打开 |
| `<var>ingui</var>` | 任意界面是否打开（含聊天） |

## 语法

### `<hideif>` / `<showif>`

第一个子节点是**布尔条件**，其余全是内容：

```xml
<hideif><var>inchat</var>聊天时看不到这行</hideif>
<showif><var>ingui</var>[背包界面专属]</showif>
<hideif><var>sneaking</var>潜行时隐藏</hideif>
```

条件走原版的 `getBooleanValue(int)`（即 `Boolean.parseBoolean`），所以任何返回 `true` / `false`
的子节点都能用 —— 本附属的 `inchat` / `ingui`，或 InGameInfoXML 自带的
`sneaking`、`sprinting`、`raining` 等等。

> ⚠️ 条件必须是**能求值成布尔**的节点。写 `<str>inchat</str>` 不会生效
> （字符串 `"inchat"` 解析为 `false`），要写 `<var>inchat</var>`。

### `<trim>`

第一个子节点是长度，其余是内容：

```xml
<trim><num>6</num>{mainhandname}</trim>
```

- 只保留前 N 个字符，**不追加省略号**
- N 小于 0 → 按 0 处理（空串）
- 长度按 Java 的 char 计（中文 1 个，emoji 这类代理对算 2 个）

### `<lengthof>`

```xml
<lengthof><var>mainhandname</var></lengthof>
```

输出 `String.length()`，支持多段内容。和 `<trim>` 配套使用。

## tag 列表

打开 InGameInfoXML 的 tag 列表会看到一个 **IGI 拓展** 分类，包含全部 6 项。

其中 4 个元素是用「文档条目」的形式注册进列表的 —— 因为 `GuiTagList` 只遍历
`TagRegistry.getRegisteredTags()`，`ValueRegistry` 里的元素根本不会出现在列表里。
代价是 `<var>hideif</var>` 之类会成为合法变量、求值为空串；说明文字里已标注「元素，不是变量」。

列表内按名字字典序排列（`TagEntry.compareTo` 比较的是 `getName()`），无法自定义顺序。

## 装在哪

放进 `mods/`，需要 InGameInfoXML 2.8.x（modid 是 **`ingameinfoxml`**，不是 `ingameinfo`）。
服务端无需安装。

## 实现要点

### 为什么依赖写 `required-before:ingameinfoxml`

InGameInfoXML 的 `ClientProxy.preInit` 顺序是：

```java
ValueRegistry.INSTANCE.init();   // 注册内置元素
core.reloadConfig();             // 立刻解析 XML
```

自定义**元素**必须在它的 preInit **之前**进注册表，否则解析时 `forName("hideif")` 返回 null，
标签直接失效。`required-before` 保证我们的 preInit 先跑。

变量（Tag）不受这个限制 —— 它们求值时才查表，但为统一起见也在这里注册。

### 为什么隐藏时不求值子节点

图标类标签（`<icon>`）在求值时会把 `InfoItem` 塞进静态列表，由渲染层单独绘制。
隐藏时若仍求值，会出现「字没了但图标还在」。直接跳过求值即可。

## 构建

```bash
./gradlew build
# 产物：build/libs/IGIExtras-<version>.jar
```

编译期依赖 InGameInfoXML 本体，放进 `libs/ingameinfo.jar`（不入库）。

## 许可

MIT。
