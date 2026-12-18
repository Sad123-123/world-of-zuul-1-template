package cn.edu.whut.sept.zuul;

/**
 * {@code back} 命令的具体实现。
 * <p>
 * 将玩家带回上一个房间。由于游戏记录了房间访问历史，
 * 重复使用该命令可以逐层回退多个房间，直到回到游戏起点。
 *
 * @author Michael Kölling and David J. Barnes
 * @version 1.0
 */
public class BackAction implements CommandAction
{
    /**
     * 执行 {@code back} 命令：回退到上一个房间。
     * <p>
     * 若历史栈为空（已在游戏起点），则提示无法回退；
     * 否则进入上一个房间并打印其长描述。
     *
     * @param game    游戏主控对象（用于回退房间）
     * @param command 解析后的命令（本命令不使用第二词）
     * @return 始终返回 {@code false}，不会导致游戏结束
     */
    @Override
    public boolean execute(Game game, Command command)
    {
        if (game.goBack()) {
            System.out.println(game.getCurrentRoom().getLongDescription());
        }
        else {
            System.out.println("You are already at the start of the game.");
        }
        return false;
    }
}
