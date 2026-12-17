package cn.edu.whut.sept.zuul;

/**
 * {@code look} 命令的具体实现。
 * <p>
 * 查看玩家当前所在房间的信息，以及房间内所有物件的描述与重量。
 *
 * @author Michael Kölling and David J. Barnes
 * @version 1.0
 */
public class LookAction implements CommandAction
{
    /**
     * 执行 {@code look} 命令：打印当前房间的长描述与房间内所有物件信息。
     *
     * @param game    游戏主控对象（用于获取当前房间）
     * @param command 解析后的命令（本命令不使用第二词）
     * @return 始终返回 {@code false}，不会导致游戏结束
     */
    @Override
    public boolean execute(Game game, Command command)
    {
        Room room = game.getCurrentRoom();
        System.out.println(room.getLongDescription());
        System.out.println(room.getItemsDescription());
        return false;
    }
}
