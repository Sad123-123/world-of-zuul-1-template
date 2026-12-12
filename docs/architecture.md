# World of Zuul 代码结构分析

> 实训任务一 · Day 2：UML 类图与部件组成描述

## 1. 工程概览

World of Zuul 是一款基于命令行的**文本冒险游戏**，采用 Java 编写，无任何第三方依赖，仅使用 JDK 标准库。工程位于包 `cn.edu.whut.sept.zuul` 下，共 **6 个类**。整体遵循简单的面向对象分层：

- **入口层**：`Main` 负责启动程序；
- **控制层**：`Game` 是游戏主控类，负责建图、循环、命令分发；
- **解析层**：`Parser` 与 `CommandWords` 共同完成用户输入的读取、校验与解析；
- **模型层**：`Command` 是命令的数据载体，`Room` 是房间实体。

## 2. UML 类图

```mermaid
classDiagram
    class Main {
        +main(String[] args) void
    }

    class Game {
        -Parser parser
        -Room currentRoom
        +Game()
        +play() void
        -createRooms() void
        -printWelcome() void
        -processCommand(Command) boolean
        -printHelp() void
        -goRoom(Command) void
        -quit(Command) boolean
    }

    class Parser {
        -CommandWords commands
        -Scanner reader
        +Parser()
        +getCommand() Command
        +showCommands() void
    }

    class Command {
        -String commandWord
        -String secondWord
        +Command(String, String)
        +getCommandWord() String
        +getSecondWord() String
        +isUnknown() boolean
        +hasSecondWord() boolean
    }

    class CommandWords {
        -String[] validCommands
        +CommandWords()
        +isCommand(String) boolean
        +showAll() void
    }

    class Room {
        -String description
        -HashMap~String, Room~ exits
        +Room(String)
        +setExit(String, Room) void
        +getShortDescription() String
        +getLongDescription() String
        -getExitString() String
        +getExit(String) Room
    }

    Main ..> Game : 创建并调用 play()
    Game *-- Parser : 组合（1）
    Game *-- Room : 组合（currentRoom）
    Parser *-- CommandWords : 组合（1）
    Parser ..> Command : 创建并返回
    Room --> Room : 出口关联（0..*）
```

## 3. 各类部件详细说明

### 3.1 `Main`（入口类）
- **职责**：程序的唯一入口，`main` 方法中创建 `Game` 实例并调用 `play()` 启动游戏。
- **属性**：无。
- **方法**：`main(String[] args)`。

### 3.2 `Game`（主控类）
- **职责**：游戏的"大脑"。负责创建并连接所有房间构成迷宫、持有解析器、运行主循环、将解析出的命令分发到对应的处理逻辑。
- **属性**：
  - `parser`：`Parser` 类型，用于读取用户输入；
  - `currentRoom`：`Room` 类型，记录玩家当前所在房间。
- **关键方法**：
  - `Game()`：构造器，调用 `createRooms()` 建图并初始化 `parser`；
  - `play()`：游戏主循环，反复"读取命令 → 处理命令"直至退出；
  - `createRooms()`：创建 5 个房间并设置出口；
  - `processCommand(Command)`：**按命令词用 if/else 链分发**（Day 5 重构目标）；
  - `printHelp()` / `goRoom()` / `quit()`：三类具体命令的实现。

### 3.3 `Parser`（解析器）
- **职责**：从标准输入读取一行用户输入，切分为命令词和第二词，校验后封装为 `Command` 返回。
- **属性**：
  - `commands`：`CommandWords`，用于判断命令是否合法；
  - `reader`：`Scanner`，绑定 `System.in`。
- **关键方法**：
  - `getCommand()`：读一行 → 切词 → 若首词合法则 `new Command(word1, word2)`，否则 `new Command(null, word2)` 表示未知命令；
  - `showCommands()`：委托 `CommandWords.showAll()` 打印命令列表。

### 3.4 `Command`（命令数据载体）
- **职责**：纯数据类，封装一条命令的两个词，并提供状态判断方法。
- **属性**：`commandWord`、`secondWord`。
- **关键方法**：
  - `isUnknown()`：`commandWord == null` 即为未知命令；
  - `hasSecondWord()`：`secondWord != null` 即有第二词。

### 3.5 `CommandWords`（命令词表）
- **职责**：维护合法命令词集合，负责命令校验与展示。
- **属性**：`validCommands`（`String[]`），当前为 `{"go", "quit", "help"}`。
- **关键方法**：
  - `isCommand(String)`：线性遍历判断某字符串是否为合法命令；
  - `showAll()`：遍历打印所有命令词。

### 3.6 `Room`（房间实体）
- **职责**：表示迷宫中的一个房间，保存描述信息和通往相邻房间的出口映射。
- **属性**：
  - `description`：房间描述；
  - `exits`：`HashMap<String, Room>`，方向字符串 → 相邻房间。
- **关键方法**：
  - `setExit(String, Room)`：登记一个方向的出口；
  - `getExit(String)`：按方向取相邻房间，不存在返回 `null`；
  - `getShortDescription()` / `getLongDescription()`：返回短/长描述（长描述含出口列表）；
  - `getExitString()`（私有）：拼接出口列表字符串。

## 4. 类间关系小结

| 关系 | 参与者 | 说明 |
|------|--------|------|
| 依赖 | `Main` → `Game` | `main` 中临时创建并调用 |
| 组合（1） | `Game` ◆— `Parser` | `Game` 持有一个解析器，同生命周期 |
| 组合（1） | `Game` ◆— `Room` | `Game` 持有 `currentRoom`，并创建全部房间实例 |
| 组合（1） | `Parser` ◆— `CommandWords` | `Parser` 持有一个命令词表 |
| 依赖 | `Parser` → `Command` | `getCommand()` 中创建并返回 |
| 自关联（0..*） | `Room` → `Room` | 通过 `exits` 映射互连成迷宫图 |

## 5. 设计特点与初步评价

- **优点**：
  - 职责划分基本清晰，模型（`Room`/`Command`）、解析（`Parser`/`CommandWords`）、控制（`Game`）分层；
  - `Room` 用 `HashMap` 存出口，相比固定方向字段更易扩展方向。
- **不足（后续任务的处理点）**：
  - `Game.processCommand()` 用 if/else 链硬编码命令分发，新增命令需改多处，违反**开闭原则**；
  - 命令词与命令实现分散在 `CommandWords` 和 `Game` 两处，耦合度高；
  - 玩家状态（当前位置）直接存于 `Game.currentRoom`，缺乏独立的 `Player` 抽象；
  - `Room` 仅支持描述与出口，尚不支持存放物件。
