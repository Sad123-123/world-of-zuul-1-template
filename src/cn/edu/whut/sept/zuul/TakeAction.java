package cn.edu.whut.sept.zuul;

/**
 * {@code take} 命令的具体实现。
 * <p>
 * 拾取当前房间内指定名称的物件放入随身携带；若拾取后超过负重上限则提示。
 *
 * @author Michael Kölling and David J. Barnes
 * @version 1.0
 */
public class TakeAction implements CommandAction
{
    /**
     * 执行 {@code take} 命令。
     * <p>
     * 处理流程：校验物件名称 → 在当前房间查找 → 检查负重 → 从房间移除并加入随身物品。
     *
     * @param game    游戏主控对象（用于获取当前房间与玩家）
     * @param command 解析后的命令，第二词为物件名称
     * @return 始终返回 {@code false}，不会导致游戏结束
     */
    @Override
    public boolean execute(Game game, Command command)
    {
        if(!command.hasSecondWord()) {
            System.out.println("Take what?");
            return false;
        }

        String itemName = command.getSecondWord();
        Player player = game.getPlayer();
        Room room = game.getCurrentRoom();

        Item item = room.findItem(itemName);
        if (item == null) {
            System.out.println("There is no such item in this room.");
            return false;
        }

        if (!player.canCarry(item)) {
            System.out.println("You cannot carry this item. It would exceed your carrying capacity.");
            return false;
        }

        room.removeItem(item);
        player.addItem(item);
        System.out.println("You took " + item.getDescription() + ".");
        return false;
    }
}
