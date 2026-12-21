package cn.edu.whut.sept.zuul;

import java.util.ArrayDeque;
import java.util.Deque;

/**
 * 该类是“World-of-Zuul”应用程序的主类。
 * <p>
 * 《World of Zuul》是一款简单的文本冒险游戏，用户可以在一些房间组成的迷宫中探险。
 * 可以通过扩展该游戏的功能使它更有趣。
 * <p>
 * 如果想开始执行这个游戏，需要创建 {@link Game} 类的一个实例并调用其
 * {@link #play()} 方法。
 * <p>
 * {@link Game} 类的实例将创建并初始化所有其他类：它创建所有房间并将它们连接成迷宫；
 * 它创建玩家 {@link Player}、命令注册表 {@link CommandRegistry} 并登记所有命令；
 * 它创建解析器接收用户输入，并将用户输入转换成命令后开始运行游戏。
 * 命令的分派采用命令（Command）模式实现，由 {@link CommandAction} 的各具体实现类负责
 * 具体命令的处理逻辑。
 *
 * @author Michael Kölling and David J. Barnes
 * @version 1.0
 */
public class Game
{
    /** 玩家默认姓名。 */
    private static final String DEFAULT_PLAYER_NAME = "player";

    /** 解析器，用于读取并解析用户的输入。 */
    private Parser parser;
    /** 玩家对象，保存玩家状态（姓名、当前房间、随身物品等）。 */
    private Player player;
    /** 命令注册表，维护命令词与命令对象的映射。 */
    private CommandRegistry registry;
    /** 房间历史记录栈，用于实现 back 命令的逐层回退。 */
    private final Deque<Room> roomHistory;

    /**
     * 使用默认玩家姓名构造游戏。
     */
    public Game()
    {
        this(DEFAULT_PLAYER_NAME);
    }

    /**
     * 构造游戏，创建房间迷宫、玩家、命令注册表与解析器。
     *
     * @param playerName 玩家姓名
     */
    public Game(String playerName)
    {
        Room startRoom = createRooms();
        player = new Player(playerName, startRoom);
        registry = new CommandRegistry();
        registerCommands();
        parser = new Parser(registry);
        roomHistory = new ArrayDeque<>();
    }

    /**
     * 向命令注册表登记游戏中所有支持的命令。
     * <p>
     * 新增命令时，只需新增一个实现 {@link CommandAction} 的类，
     * 并在此处增加一行 {@code register} 调用即可，无需改动命令分派逻辑。
     */
    private void registerCommands()
    {
        registry.register("help", new HelpAction());
        registry.register("go", new GoAction());
        registry.register("quit", new QuitAction());
        registry.register("look", new LookAction());
        registry.register("back", new BackAction());
        registry.register("take", new TakeAction());
        registry.register("drop", new DropAction());
        registry.register("items", new ItemsAction());
        registry.register("eat", new EatAction());
    }

    /**
     * 创建所有房间对象并连接其出口，用以构建迷宫。
     * <p>
     * 共创建 5 个房间（outside、theater、pub、lab、office），
     * 并通过 {@link Room#setExit(String, Room)} 建立它们之间的方向联系；
     * 向房间中放置物件，并随机选择一个房间放置 magic cookie。
     *
     * @return 游戏的起点房间（outside）
     */
    private Room createRooms()
    {
        Room outside, theater, pub, lab, office;

        // 创建房间
        outside = new Room("outside the main entrance of the university");
        theater = new Room("in a lecture theater");
        pub = new Room("in the campus pub");
        lab = new Room("in a computing lab");
        office = new Room("in the computing admin office");

        // 初始化各房间的出口
        outside.setExit("east", theater);
        outside.setExit("south", lab);
        outside.setExit("west", pub);

        theater.setExit("west", outside);

        pub.setExit("east", outside);

        lab.setExit("north", outside);
        lab.setExit("east", office);

        office.setExit("west", lab);

        // 向房间中放置物件
        outside.addItem(new Item("sign", "a university sign", 10.0));
        outside.addItem(new Item("bench", "a wooden bench", 25.0));
        theater.addItem(new Item("projector", "a projector", 12.0));
        pub.addItem(new Item("beer", "a pint of beer", 0.5));
        pub.addItem(new Item("stool", "a bar stool", 5.0));
        lab.addItem(new Item("computer", "a computer", 8.0));
        lab.addItem(new Item("keyboard", "a keyboard", 1.0));
        office.addItem(new Item("cabinet", "a filing cabinet", 40.0));

        // 随机选择一个房间放置 magic cookie
        Room[] rooms = { outside, theater, pub, lab, office };
        int randomIndex = (int) (Math.random() * rooms.length);
        rooms[randomIndex].addItem(new Item(EatAction.COOKIE_NAME,
                EatAction.COOKIE_DESCRIPTION, EatAction.COOKIE_WEIGHT));

        return outside;  // 游戏从 outside 房间开始
    }

    /**
     * 游戏主控循环。
     * <p>
     * 打印欢迎信息后进入主循环：反复读取用户命令并执行，
     * 直到用户输入退出命令，最后打印告别语并结束程序。
     */
    public void play()
    {
        printWelcome();

        // 进入主命令循环：反复读取命令并执行，直到游戏结束
        boolean finished = false;
        while (! finished) {
            Command command = parser.getCommand();
            finished = processCommand(command);
        }
        System.out.println("Thank you for playing.  Good bye.");
    }

    /**
     * 向用户输出欢迎信息，并展示起点房间的描述。
     */
    private void printWelcome()
    {
        System.out.println();
        System.out.println("Welcome to the World of Zuul!");
        System.out.println("World of Zuul is a new, incredibly boring adventure game.");
        System.out.println("Type 'help' if you need help.");
        System.out.println();
        System.out.println(getCurrentRoom().getLongDescription());
    }

    /**
     * 执行用户输入的游戏指令。
     * <p>
     * 采用命令（Command）模式：根据命令词从 {@link CommandRegistry} 中查找对应的
     * {@link CommandAction} 并调用其 {@link CommandAction#execute(Game, Command)} 方法，
     * 将命令处理逻辑从 if/else 链解耦为多态调用，使新命令的加入更轻松。
     *
     * @param command 待处理的游戏指令，由解析器从用户输入内容生成
     * @return 如果执行的是游戏结束指令，则返回 {@code true}；否则返回 {@code false}
     */
    private boolean processCommand(Command command)
    {
        if(command.isUnknown()) {
            System.out.println("I don't know what you mean...");
            return false;
        }

        // 根据命令词查找对应的命令对象
        CommandAction action = registry.getAction(command.getCommandWord());
        if (action == null) {
            System.out.println("I don't know what you mean...");
            return false;
        }
        return action.execute(this, command);
    }

    /**
     * 打印所有可用的命令词，供 {@code help} 命令调用。
     */
    public void showCommands()
    {
        registry.showAll();
    }

    /**
     * 返回玩家对象。
     *
     * @return 玩家对象
     */
    public Player getPlayer()
    {
        return player;
    }

    /**
     * 返回玩家当前所在的房间。
     *
     * @return 当前房间
     */
    public Room getCurrentRoom()
    {
        return player.getCurrentRoom();
    }

    /**
     * 移动到指定房间，并在移动前将当前房间记录到历史栈中，供 {@code back} 命令回退。
     *
     * @param nextRoom 要进入的房间
     */
    public void moveTo(Room nextRoom)
    {
        roomHistory.push(player.getCurrentRoom());  // 记录离开的房间
        player.setCurrentRoom(nextRoom);
    }

    /**
     * 回退到上一个房间。
     * <p>
     * 从历史栈中弹出上一个房间并进入；若历史栈为空（已在游戏起点），
     * 则无法回退。
     *
     * @return 若成功回退返回 {@code true}，否则返回 {@code false}
     */
    public boolean goBack()
    {
        if (roomHistory.isEmpty()) {
            return false;
        }
        player.setCurrentRoom(roomHistory.pop());
        return true;
    }
}
