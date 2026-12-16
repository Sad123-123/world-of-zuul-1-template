package cn.edu.whut.sept.zuul;

/**
 * 命令执行接口，是命令（Command）模式中的“Command”角色。
 * <p>
 * 每一种游戏命令对应一个实现该接口的具体命令类，由 {@link CommandRegistry}
 * 按命令词注册。游戏主控类 {@link Game} 通过命令词查找对应的命令对象并调用
 * {@link #execute(Game, Command)}，从而将命令的分派从 if/else 链解耦为多态调用。
 *
 * @author Michael Kölling and David J. Barnes
 * @version 1.0
 */
public interface CommandAction
{
    /**
     * 执行该命令对应的处理逻辑。
     *
     * @param game    游戏主控对象，作为命令执行的“接收者”，提供当前房间等状态
     * @param command 解析后的命令，携带命令词与第二词
     * @return 若该命令导致游戏结束则返回 {@code true}，否则返回 {@code false}
     */
    boolean execute(Game game, Command command);
}
