package cn.edu.whut.sept.zuul;

/**
 * {@code items} 命令的具体实现。
 * <p>
 * 打印当前房间内所有物件及其总重量，以及玩家随身携带的所有物件及其总重量。
 *
 * @author Michael Kölling and David J. Barnes
 * @version 1.0
 */
public class ItemsAction implements CommandAction
{
    /**
     * 执行 {@code items} 命令。
     * <p>
     * 分别委托 {@link Room#getItemsDescription()} 与 {@link Player#getItemsDescription()}
     * 生成房间物件与随身物件的描述信息，避免重复的格式化逻辑。
     *
     * @param game    游戏主控对象（用于获取当前房间与玩家）
     * @param command 解析后的命令（本命令不使用第二词）
     * @return 始终返回 {@code false}，不会导致游戏结束
     */
    @Override
    public boolean execute(Game game, Command command)
    {
        System.out.println(game.getCurrentRoom().getItemsDescription());
        System.out.println(game.getPlayer().getItemsDescription());
        return false;
    }
}
