package cn.edu.whut.sept.zuul;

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
 * 它创建解析器接收用户输入，并将用户输入转换成命令后开始运行游戏。
 *
 * @author Michael Kölling and David J. Barnes
 * @version 1.0
 */
public class Game
{
    /** 解析器，用于读取并解析用户的输入。 */
    private Parser parser;
    /** 玩家当前所在的房间。 */
    private Room currentRoom;

    /**
     * 构造游戏，创建房间迷宫并初始化解析器。
     */
    public Game()
    {
        createRooms();
        parser = new Parser();
    }

    /**
     * 创建所有房间对象并连接其出口，用以构建迷宫。
     * <p>
     * 共创建 5 个房间（outside、theater、pub、lab、office），
     * 并通过 {@link Room#setExit(String, Room)} 建立它们之间的方向联系，
     * 最后将起点房间设为 outside。
     */
    private void createRooms()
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

        currentRoom = outside;  // 游戏从 outside 房间开始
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
        System.out.println(currentRoom.getLongDescription());
    }

    /**
     * 执行用户输入的游戏指令。
     * <p>
     * 注意：当前实现使用一连串 {@code if/else} 语句根据命令词分派到不同的处理逻辑。
     * 从面向对象设计原则来看，这种方案不够理想——每新增一个命令都要在此处增加一个
     * 分支，导致该方法不断膨胀。后续任务中将通过“命令模式”对其进行重构，
     * 使命令处理更模块化，新命令的加入更轻松。
     *
     * @param command 待处理的游戏指令，由解析器从用户输入内容生成
     * @return 如果执行的是游戏结束指令，则返回 {@code true}；否则返回 {@code false}
     */
    private boolean processCommand(Command command)
    {
        boolean wantToQuit = false;

        // 未知命令：打印提示后直接返回，不结束游戏
        if(command.isUnknown()) {
            System.out.println("I don't know what you mean...");
            return false;
        }

        // 根据命令词分派到对应的处理逻辑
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
        // 其余命令均不识别（理论上不会到达，因为 CommandWords 已做校验）
        return wantToQuit;
    }

    // 以下为用户命令的具体实现：

    /**
     * 执行 {@code help} 指令，在终端打印游戏帮助信息，
     * 其中包括游戏中用户可以输入的所有命令列表。
     */
    private void printHelp()
    {
        System.out.println("You are lost. You are alone. You wander");
        System.out.println("around at the university.");
        System.out.println();
        System.out.println("Your command words are:");
        parser.showCommands();
    }

    /**
     * 执行 {@code go} 指令，向房间的指定方向出口移动。
     * <p>
     * 如果该出口连接了另一个房间，则进入该房间并打印其长描述；
     * 如果命令没有指定方向，或该方向没有出口，则打印对应的错误提示。
     *
     * @param command 携带移动方向的游戏指令
     */
    private void goRoom(Command command)
    {
        if(!command.hasSecondWord()) {
            // 命令没有携带方向，无法确定去向
            System.out.println("Go where?");
            return;
        }

        String direction = command.getSecondWord();

        // 尝试离开当前房间，获取目标方向的相邻房间
        Room nextRoom = currentRoom.getExit(direction);

        if (nextRoom == null) {
            // 该方向没有出口
            System.out.println("There is no door!");
        }
        else {
            // 移动成功，切换当前房间并打印新房间描述
            currentRoom = nextRoom;
            System.out.println(currentRoom.getLongDescription());
        }
    }

    /**
     * 执行 {@code quit} 指令，用于退出游戏。
     * <p>
     * 如果命令中带有其他参数，则进一步询问用户是否真的要退出；
     * 否则确认退出。
     *
     * @param command 待处理的退出指令
     * @return 如果游戏需要退出则返回 {@code true}，否则返回 {@code false}
     */
    private boolean quit(Command command)
    {
        if(command.hasSecondWord()) {
            System.out.println("Quit what?");
            return false;
        }
        else {
            return true;  // 发出退出信号
        }
    }
}
