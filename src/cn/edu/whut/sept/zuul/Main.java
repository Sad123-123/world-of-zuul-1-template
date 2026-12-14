package cn.edu.whut.sept.zuul;

/**
 * 程序入口类。
 * <p>
 * 该类是“World-of-Zuul”文本冒险游戏的启动器，负责创建游戏主控对象
 * {@link Game} 并调用其 {@link Game#play()} 方法开始游戏。
 *
 * @author Michael Kölling and David J. Barnes
 * @version 1.0
 */
public class Main {

    /**
     * 私有构造器，禁止实例化。
     * <p>
     * 该类仅作为程序入口，只提供静态的 {@link #main(String[])} 方法，
     * 无需创建实例。
     */
    private Main() {
    }

    /**
     * 程序主入口。
     * <p>
     * 创建 {@link Game} 实例（在其构造过程中完成房间迷宫与解析器的初始化），
     * 随后调用 {@code play()} 进入游戏主循环，直到用户输入 {@code quit} 命令退出。
     *
     * @param args 命令行参数（本游戏当前未使用）
     */
    public static void main(String[] args) {
        Game game = new Game();
        game.play();
    }
}
