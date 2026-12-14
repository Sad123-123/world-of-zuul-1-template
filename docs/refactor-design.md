# Command 模式重构设计文档

> 实训任务一 · Day 5：设计缺陷分析 + 解决方案设计
> 对应 README「任务 3 · 扩充和维护样例工程」中关于 `processCommand()` 的改进要求

## 1. 背景与现状

当前游戏中，`Game.processCommand()` 负责把解析出的命令分派到对应的处理逻辑，
其实现是一连串 `if/else` 语句：

```java
private boolean processCommand(Command command)
{
    boolean wantToQuit = false;

    if(command.isUnknown()) {
        System.out.println("I don't know what you mean...");
        return false;
    }

    String commandWord = command.getCommandWord();
    if (commandWord.equals("help")) {
        printHelp();
    }
    else if (commandWord.equals("go")) {
        goRoom(command);
    }
    else if (commandWord.equals("quit")) {
        wantToQuit = quit(command);
    }
    return wantToQuit;
}
```

与之配套，合法命令词集中在 `CommandWords.validCommands` 数组里：

```java
private static final String[] validCommands = { "go", "quit", "help" };
```

## 2. 缺陷分析

| 缺陷 | 说明 |
|------|------|
| **违反开闭原则（OCP）** | 每新增一个命令，都要在 `processCommand()` 中再加一个 `else if` 分支，即在“对修改开放”，而非“对扩展开放、对修改关闭”。 |
| **方法膨胀** | 随着命令增多，`processCommand()` 会持续变长，可读性、可维护性下降。 |
| **职责过重（违反单一职责 SRP）** | `Game` 既要建图、跑主循环，又要知道每个命令的详细处理逻辑，承担了过多的职责。 |
| **命令信息分散** | 命令词与命令实现分处 `CommandWords`（词表）与 `Game`（处理逻辑）两处，改动一处容易漏改另一处，耦合度高。 |

## 3. 设计目标

1. 命令的处理**模块化**：每个命令一个独立的类，互不影响。
2. **新增命令更轻松**：增加新命令不再需要改动 `processCommand()` 的分支结构。
3. 保持原有游戏行为不变，返回语义不变（`execute` 返回是否退出游戏）。

## 4. 解决方案：Command（命令）模式

**核心思想**：把“一个命令该如何执行”封装为一个个独立的对象，`Game` 只负责
“按命令词查找对应的命令对象并调用它”，而不再关心每个命令的具体实现。

### 4.1 模式角色映射

| 模式角色 | 对应组件 | 说明 |
|----------|----------|------|
| Command（命令接口） | `CommandAction` | 声明统一的 `execute(...)` 方法 |
| ConcreteCommand（具体命令） | `HelpAction` / `GoAction` / `QuitAction` | 各自实现某一种命令的处理逻辑 |
| Invoker（调用者） | `Game` | 持有注册表，按命令词找到命令对象并调用 |
| Receiver（接收者） | `Game`（作为参数传入） | 命令执行时操作的对象（当前房间、解析器等） |
| 参数对象 | `Command`（沿用现有数据类） | 携带命令词与第二词，作为 `execute` 的入参 |

### 4.2 组件设计

**① 命令接口 `CommandAction`**（新增）

```java
public interface CommandAction {
    /**
     * 执行该命令。
     * @param game    游戏主控对象，命令执行所需的接收者
     * @param command 解析后的命令（含命令词与第二词）
     * @return 若该命令导致游戏结束则返回 true，否则返回 false
     */
    boolean execute(Game game, Command command);
}
```

**② 具体命令类**（新增 3 个，把原 `Game` 中的私有方法迁出）

```java
// HelpAction —— 对应原 printHelp()
public class HelpAction implements CommandAction {
    public boolean execute(Game game, Command command) {
        // 打印帮助信息与命令列表
        ...
        return false;
    }
}

// GoAction —— 对应原 goRoom()
public class GoAction implements CommandAction {
    public boolean execute(Game game, Command command) {
        // 校验方向、切换房间、打印描述
        ...
        return false;
    }
}

// QuitAction —— 对应原 quit()
public class QuitAction implements CommandAction {
    public boolean execute(Game game, Command command) {
        // 校验第二词、决定是否退出
        ...
        return true / false;
    }
}
```

**③ 命令注册表 `CommandRegistry`**（新增，取代 `CommandWords` 的数组职责）

```java
public class CommandRegistry {
    private final Map<String, CommandAction> actions = new HashMap<>();

    public void register(String commandWord, CommandAction action) {
        actions.put(commandWord, action);
    }

    public CommandAction getAction(String commandWord) {
        return actions.get(commandWord);
    }

    public boolean isCommand(String word) {
        return actions.containsKey(word);
    }

    public void showAll() {
        // 打印所有命令词（即 map 的 key）
    }
}
```

**④ `Game` 改造**（`processCommand()` 由 if/else 链变为查表调用）

```java
private boolean processCommand(Command command)
{
    if(command.isUnknown()) {
        System.out.println("I don't know what you mean...");
        return false;
    }

    CommandAction action = registry.getAction(command.getCommandWord());
    if (action == null) {
        System.out.println("I don't know what you mean...");
        return false;
    }
    return action.execute(this, command);
}
```

同时，`Game` 需要为命令类暴露必要的访问接口（如 `getCurrentRoom()`、
`setCurrentRoom()`、`showCommands()`），或在构造时把注册表注入。

### 4.3 新增命令的前后对比

**重构前**（新增 `look` 命令需要改 3 处、且侵入核心方法）：

1. 在 `CommandWords.validCommands` 数组加 `"look"`；
2. 在 `Game.processCommand()` 的 if/else 链中加一个 `else if` 分支；
3. 在 `Game` 中新增一个 `look(...)` 私有方法。

**重构后**（新增 `look` 命令只需 2 步、不再改动核心分派逻辑）：

1. 新建 `LookAction implements CommandAction`，实现 `execute()`；
2. 在注册处加一行 `registry.register("look", new LookAction());`。

`processCommand()` 与既有命令类**完全不用动**。

## 5. 重构后的 UML 类图

```mermaid
classDiagram
    class Game {
        -Parser parser
        -Room currentRoom
        -CommandRegistry registry
        +Game()
        +play() void
        -createRooms() void
        -printWelcome() void
        -processCommand(Command) boolean
        +getCurrentRoom() Room
        +setCurrentRoom(Room) void
    }

    class CommandAction {
        <<interface>>
        +execute(Game, Command) boolean
    }

    class HelpAction {
        +execute(Game, Command) boolean
    }

    class GoAction {
        +execute(Game, Command) boolean
    }

    class QuitAction {
        +execute(Game, Command) boolean
    }

    class CommandRegistry {
        -Map~String, CommandAction~ actions
        +register(String, CommandAction) void
        +getAction(String) CommandAction
        +isCommand(String) boolean
        +showAll() void
    }

    class Parser {
        -CommandRegistry commands
        +getCommand() Command
        +showCommands() void
    }

    class Command {
        -String commandWord
        -String secondWord
        +getCommandWord() String
        +getSecondWord() String
        +isUnknown() boolean
        +hasSecondWord() boolean
    }

    class Room

    Game --> CommandRegistry : 持有
    Game ..> CommandAction : 调用 execute()
    HelpAction ..|> CommandAction
    GoAction ..|> CommandAction
    QuitAction ..|> CommandAction
    CommandRegistry o-- CommandAction : 注册多个
    Parser --> CommandRegistry : 校验用
    Parser ..> Command : 创建
    CommandAction ..> Command : 参数
```

## 6. 实现步骤（Day 6 路线图）

1. 新增接口 `CommandAction`；
2. 新增 `HelpAction`、`GoAction`、`QuitAction` 三个具体命令类，迁移原逻辑；
3. 新增 `CommandRegistry`，改造 `Parser`/`CommandWords` 使其通过注册表校验命令；
4. 改造 `Game`：去掉 if/else 链，改为查表调用 `execute()`；补充必要的访问方法；
5. 手工回归测试：`help` / `go` / `quit` 行为与重构前完全一致；
6. 提交代码。

## 7. 测试要点

- `help` 正常打印命令列表；
- `go east` / `go west` 正常切换房间；`go`（无方向）提示 `Go where?`；`go xxx`（无此方向）提示 `There is no door!`；
- `quit` 正常退出；`quit xxx` 提示 `Quit what?` 且不退出；
- 未知命令提示 `I don't know what you mean...`；
- 以上行为需与重构前保持一致（回归测试）。
