# 软件工程实训任务一：代码规范与标注 —— 实训报告

## 1. 项目概述

**World of Zuul** 是一款基于命令行的文本冒险游戏，玩家在大学校园的若干房间组成的迷宫中移动、探索并拾取物件。原始样例工程使用 Java 编写，无任何第三方依赖，包结构为 `cn.edu.whut.sept.zuul`。

本报告包含两部分内容：

1. **样例工程的代码结构分析**（UML 类图 + 文字说明）；
2. **改进的功能实现说明**（设计缺陷修正 + 三项功能扩充）。

## 2. 样例工程代码结构分析

### 2.1 原始代码结构

原始样例工程共 **6 个类**，职责划分如下：

| 类 | 职责 |
|----|------|
| `Main` | 程序入口，创建 `Game` 并调用 `play()` |
| `Game` | 主控类：创建并连接房间、持有解析器、运行主循环、按 if/else 链分发命令 |
| `Parser` | 读取并解析用户输入为 `Command` 对象 |
| `Command` | 命令数据载体，保存命令词与第二词 |
| `CommandWords` | 合法命令词数组，负责命令校验与展示 |
| `Room` | 房间实体，保存描述与出口映射 |

### 2.2 原始 UML 类图

```mermaid
classDiagram
    class Main {
        +main(String[] args) void
    }
    class Game {
        -Parser parser
        -Room currentRoom
        +play() void
        -processCommand(Command) boolean
        -printHelp() void
        -goRoom(Command) void
        -quit(Command) boolean
    }
    class Parser {
        -CommandWords commands
        -Scanner reader
        +getCommand() Command
    }
    class Command {
        -String commandWord
        -String secondWord
        +isUnknown() boolean
        +hasSecondWord() boolean
    }
    class CommandWords {
        -String[] validCommands
        +isCommand(String) boolean
    }
    class Room {
        -String description
        -HashMap~String, Room~ exits
        +setExit(String, Room) void
        +getExit(String) Room
    }

    Main ..> Game : 创建并调用 play()
    Game *-- Parser : 组合
    Game *-- Room : currentRoom
    Parser *-- CommandWords : 组合
    Parser ..> Command : 创建
    Room --> Room : 出口关联（0..*）
```

### 2.3 设计缺陷

原始样例工程存在的主要设计问题集中在 `Game.processCommand()`：

- **违反开闭原则（OCP）**：命令分发使用 if/else 链，每新增一个命令都要改动该方法；
- **方法膨胀**：随着命令增多，`processCommand()` 会持续变长；
- **职责过重（违反 SRP）**：`Game` 同时承担建图、循环、命令实现等多重职责；
- **命令信息分散**：命令词（`CommandWords`）与命令实现（`Game`）分处两处，易漏改。

## 3. 改进一：Command 模式重构

针对上述缺陷，采用**命令（Command）模式**重构命令分派逻辑：

- 新增命令接口 `CommandAction`（`execute(Game, Command)`）；
- 每个命令一个独立类（`HelpAction`、`GoAction`、`QuitAction` 等）；
- 新增 `CommandRegistry` 注册表，维护“命令词 → 命令对象”映射，取代 `CommandWords`；
- `Game.processCommand()` 由 if/else 链改为**查表调用**：

```java
CommandAction action = registry.getAction(command.getCommandWord());
return action.execute(this, command);
```

**效果**：新增命令只需「新增一个 `XxxAction` 类 + 一行 `registry.register(...)`」，完全无需改动命令分派逻辑。

## 4. 功能扩充实现说明

基于命令模式，共实现三项功能扩充（对应 README 任务 4）。

### 4.1 look 命令与房间物件（扩充点 1）

- 新增 `Item` 类（名称、描述、重量）；
- `Room` 支持存放任意数量的物件（`addItem` / `removeItem` / `findItem` / `getItems` / `getTotalWeight`）；
- 新增 `LookAction`：打印当前房间描述与房间内所有物件信息；
- 在 `Game.createRooms()` 中为各房间放置了若干物件。

### 4.2 back 命令（扩充点 2、3）

- `Game` 维护一个房间历史栈 `roomHistory`（`Deque<Room>`）；
- 每次 `go` 移动前通过 `moveTo()` 将当前房间压栈；
- 新增 `BackAction`：`goBack()` 弹出栈顶回退到上一个房间；
- 重复使用 `back` 可逐层回退，直到回到起点（栈空时提示“已在起点”）。

### 4.3 Player 类与 take / drop / items / eat cookie（扩充点 5）

- 新增 `Player` 类：保存姓名、当前房间、随身物品列表与负重上限（默认 50 kg）；
- 玩家的当前房间从 `Game` 迁移到 `Player`，`Game` 改为持有 `Player` 并委托；
- 新增命令：
  - `take <物件>`：拾取房间内指定物件，超重时提示；
  - `drop <物件>` / `drop all`：丢弃某件或全部随身物品；
  - `items`：打印房间物件及总重量，以及随身物品及总重量；
  - `eat cookie`：吃掉随身携带的 magic cookie，负重上限 +50 kg；
- magic cookie 随机放置在某一个房间中。

## 5. 重构后的整体结构

重构并扩充后，工程共 **20 个源文件**，最终 UML 类图如下：

```mermaid
classDiagram
    class Main {
        +main(String[] args) void
    }
    class Game {
        -Parser parser
        -Player player
        -CommandRegistry registry
        -Deque~Room~ roomHistory
        +play() void
        +getPlayer() Player
        +getCurrentRoom() Room
        +moveTo(Room) void
        +goBack() boolean
        +showCommands() void
    }
    class Parser {
        -CommandRegistry commands
        +getCommand() Command
    }
    class Command {
        -String commandWord
        -String secondWord
        +isUnknown() boolean
        +hasSecondWord() boolean
    }
    class CommandRegistry {
        -Map~String, CommandAction~ actions
        +register(String, CommandAction) void
        +getAction(String) CommandAction
        +isCommand(String) boolean
    }
    class CommandAction {
        <<interface>>
        +execute(Game, Command) boolean
    }
    class Player {
        -String name
        -Room currentRoom
        -List~Item~ inventory
        -double maxWeight
        +canCarry(Item) boolean
        +getTotalWeight() double
        +increaseMaxWeight(double) void
    }
    class Room {
        -String description
        -HashMap~String, Room~ exits
        -List~Item~ items
        +setExit(String, Room) void
        +getExit(String) Room
        +addItem(Item) void
        +findItem(String) Item
    }
    class Item {
        -String name
        -String description
        -double weight
    }

    class HelpAction
    class GoAction
    class QuitAction
    class LookAction
    class BackAction
    class TakeAction
    class DropAction
    class ItemsAction
    class EatAction

    Main ..> Game : 启动
    Game *-- Parser
    Game *-- Player
    Game *-- CommandRegistry
    Parser ..> Command
    Parser --> CommandRegistry
    CommandRegistry o-- CommandAction
    Player --> Room : 当前房间
    Player o-- Item : 随身物品
    Room o-- Item : 房间物品
    Room --> Room : 出口
    CommandAction <|.. HelpAction
    CommandAction <|.. GoAction
    CommandAction <|.. QuitAction
    CommandAction <|.. LookAction
    CommandAction <|.. BackAction
    CommandAction <|.. TakeAction
    CommandAction <|.. DropAction
    CommandAction <|.. ItemsAction
    CommandAction <|.. EatAction
```

## 6. 单元测试

采用 **Maven + JUnit 5** 编写单元测试（`pom.xml` + `test/` 目录），针对改进与扩充的核心逻辑共编写 **27 个测试用例**，覆盖 6 个测试类：

| 测试类 | 覆盖内容 | 用例数 |
|--------|----------|--------|
| `ItemTest` | 物件的名称/描述/重量/展示信息 | 2 |
| `RoomTest` | 物件增删查、总重量、出口 | 6 |
| `PlayerTest` | 负重上限、`canCarry`、增重、物品管理 | 8 |
| `CommandTest` | 命令词/第二词/未知命令判断 | 3 |
| `CommandRegistryTest` | 命令登记/查找/校验 | 4 |
| `GameTest` | 初始房间、移动与 back 回退逻辑 | 4 |

执行结果：

```
Tests run: 27, Failures: 0, Errors: 0, Skipped: 0
BUILD SUCCESS
```

运行方式：在项目根目录执行 `mvn test`。

## 7. 总结

通过本次实训，完成了以下工作：

1. **阅读与理解**样例工程，并绘制 UML 类图描述其结构；
2. **代码标注**：按 Javadoc 规范对全部源码补充了类、方法、字段、参数等层次的注释；
3. **设计改进**：用 Command 模式重构 `processCommand()` 的 if/else 链，消除了开闭原则违规与职责过重问题；
4. **功能扩充**：实现 look / back / Player（take·drop·items·eat cookie）三项功能；
5. **单元测试**：基于 JUnit 5 编写 27 个测试用例并全部通过。

重构后的代码**模块化程度更高、扩展性更强**，新增命令的成本从“改动多处核心逻辑”降低为“新增一个类 + 一行注册”，充分体现了面向对象设计原则与设计模式的价值。

## 8. 后续优化（Day 11–14）

在基础任务完成后，又进行了四天优化：

- **Day 11 代码质量**：命令注册表改用 `LinkedHashMap`（`help` 输出确定性）；提取 magic cookie 常量；玩家姓名可配置；统一 `look`/`items` 的物件展示逻辑。
- **Day 12 测试扩展**：为 9 个命令类补充单元测试，覆盖超重、`drop all`、无饼干 `eat` 等边界，测试用例增至 55 个。
- **Day 13 结构解耦**：抽取 `World` 类，将建图与物件布置从 `Game` 迁出（单一职责原则）。
- **Day 14 新功能与 CI**：新增传输房间 `TransporterRoom`（进入后随机传送）；新增 GitHub Actions 工作流（push 时执行 `mvn test`）；更新 README 运行说明。
