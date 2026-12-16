package cn.edu.whut.sept.zuul;

/**
 * {@code help} 命令的具体实现。
 * <p>
 * 打印游戏帮助信息，以及当前游戏中所有可用的命令列表。
 *
 * @author Michael Kölling and David J. Barnes
 * @version 1.0
 */
public class HelpAction implements CommandAction
{
    /**
     * 执行 {@code help} 命令：输出帮助信息与命令列表。
     *
     * @param game    游戏主控对象（用于获取命令列表）
     * @param command 解析后的命令（本命令不使用第二词）
     * @return 始终返回 {@code false}，不会导致游戏结束
     */
    @Override
    public boolean execute(Game game, Command command)
    {
        System.out.println("You are lost. You are alone. You wander");
        System.out.println("around at the university.");
        System.out.println();
        System.out.println("Your command words are:");
        game.showCommands();
        return false;
    }
}
