# World of Zuul 运行与代码逻辑笔记

> 实训任务一 · Day 1：环境搭建、运行与代码通读

## 1. 运行方法

### 环境要求
- JDK 21（`java` / `javac`）
- 无第三方依赖，纯标准库

### 编译与运行
在项目根目录下执行：

```bash
# 编译（源码使用 UTF-8 编码，需显式指定）
javac -encoding UTF-8 -d out src/cn/edu/whut/sept/zuul/*.java

# 运行
java -Dfile.encoding=UTF-8 -cp out cn.edu.whut.sept.zuul.Main
```

> `out/` 目录已在 `.gitignore` 中忽略。

### 游戏命令
| 命令 | 格式 | 作用 |
|------|------|------|
| `help` | `help` | 打印帮助信息和可用命令列表 |
| `go` | `go <direction>` | 向指定方向移动（方向：`east` / `west` / `south` / `north`） |
| `quit` | `quit` | 退出游戏 |

## 2. 项目概览

- **项目名称**：World of Zuul（软件工程实训任务一：代码规范与标注）
- **语言**：Java（纯标准库）
- **包结构**：`cn.edu.whut.sept.zuul`
- **游戏类型**：文本冒险游戏，玩家在大学校园的若干房间组成的迷宫中移动探险

## 3. 代码结构与部件组成

工程共 **6 个源文件**，各自职责如下：

| 类 | 职责 |
|----|------|
| `Main` | 程序入口，创建 `Game` 实例并调用 `play()` 启动游戏 |
| `Game` | 主控类：创建并连接所有房间（迷宫）、持有解析器、运行游戏主循环、分发用户命令 |
| `Parser` | 读取用户命令行输入，将其解析为 `Command` 对象（命令词 + 第二词） |
| `Command` | 命令数据载体，保存命令词与第二词，提供 `isUnknown()` / `hasSecondWord()` 判断 |
| `CommandWords` | 合法命令词表（当前仅 `go` / `quit` / `help`），负责校验与展示 |
| `Room` | 房间实体，保存房间描述与出口映射（`HashMap<String, Room>`） |

### 类之间的调用关系
```
Main ──创建──> Game ──持有──> Parser ──持有──> CommandWords
                 │                        │
                 │ 创建/持有               └─解析出──> Command
                 ▼
               Room (多个实例，通过 setExit 互连成迷宫)
```

## 4. 游戏逻辑流程

1. `Main.main` 创建 `Game` 对象。
2. `Game` 构造函数调用 `createRooms()` 创建 5 个房间并互相连接，然后创建 `Parser`。
3. `Game.play()` 打印欢迎信息，进入**主循环**：
   - `parser.getCommand()` 读取并解析用户输入；
   - `processCommand(command)` 根据命令词分发到 `printHelp()` / `goRoom()` / `quit()`；
   - 直到 `quit` 命令返回 `true`，循环结束，打印告别语。

### 初始房间地图（迷宫布局）
```
        ┌────────┐
        │outside │
        │ (起点)  │
        └──┬──┬──┘
  west     │  │     south
  ┌────┐   │  └──────► ┌────┐   east   ┌────────┐
  │pub │◄──┘ (east)    │lab │─────────►│office  │
  └────┘               └────┘          └────────┘
  (east→outside)       (north→outside) (west→lab)

        ┌────────┐
theater │ (east) │◄──── outside 向东
        └────────┘  (theater 只有 west 出口回 outside)
```

各房间出口一览：

| 房间 | 出口 |
|------|------|
| outside（主入口外） | east→theater，south→lab，west→pub |
| theater（演讲厅） | west→outside |
| pub（校园酒吧） | east→outside |
| lab（机房） | north→outside，east→office |
| office（行政办公室） | west→lab |

## 5. 各命令处理逻辑

`Game.processCommand()` 中通过一连串 `if/else` 分发命令（**Day 5 重构的目标点**）：

- **未知命令**：`command.isUnknown()` 为真时打印 `I don't know what you mean...`
- **`help`**：调用 `printHelp()`，经 `parser.showCommands()` 打印 `CommandWords` 中的合法命令列表。
- **`go`**：调用 `goRoom()`，无第二词则提示 `Go where?`；否则通过 `currentRoom.getExit(direction)` 取目标房间，为 `null` 打印 `There is no door!`，否则切换 `currentRoom` 并打印新房间描述。
- **`quit`**：调用 `quit()`，若带第二词则提示 `Quit what?` 不退出，否则返回 `true` 结束游戏。

## 6. 初步观察（为后续任务铺垫）

- 命令词硬编码在 `CommandWords` 的 `validCommands` 数组中，且 `Game.processCommand()` 用 `if/else` 链分发，**新增命令需同时改动多处**，违反开闭原则，是 Day 5–6 的明确重构点。
- `Room` 仅支持描述与出口，尚不支持存放物件，对应 Day 7 的功能扩充。
- 游戏中玩家状态（当前位置）直接保存在 `Game.currentRoom`，没有独立的 `Player` 类，对应 Day 9 的扩充。
