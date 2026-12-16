package cn.edu.whut.sept.zuul;

/**
 * {@code quit} 命令的具体实现。
 * <p>
 * 用于退出游戏：若命令中带有其他参数，则询问用户是否真的要退出；
 * 否则确认退出。
 *
 * @author Michael Kölling and David J. Barnes
 * @version 1.0
 */
public class QuitAction implements CommandAction
{
    /**
     * 执行 {@code quit} 命令。
     *
     * @param game    游戏主控对象（本命令未使用）
     * @param command 解析后的命令，用于判断是否携带多余参数
     * @return 若确认退出返回 {@code true}，否则返回 {@code false}
     */
    @Override
    public boolean execute(Game game, Command command)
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
