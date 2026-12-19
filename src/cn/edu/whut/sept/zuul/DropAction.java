package cn.edu.whut.sept.zuul;

import java.util.List;

/**
 * {@code drop} 命令的具体实现。
 * <p>
 * 丢弃随身携带的某件物品；若参数为 {@code all}，则丢弃全部随身物品。
 *
 * @author Michael Kölling and David J. Barnes
 * @version 1.0
 */
public class DropAction implements CommandAction
{
    /**
     * 执行 {@code drop} 命令。
     *
     * @param game    游戏主控对象（用于获取当前房间与玩家）
     * @param command 解析后的命令，第二词为物件名称或 {@code all}
     * @return 始终返回 {@code false}，不会导致游戏结束
     */
    @Override
    public boolean execute(Game game, Command command)
    {
        if(!command.hasSecondWord()) {
            System.out.println("Drop what?");
            return false;
        }

        String target = command.getSecondWord();
        Player player = game.getPlayer();
        Room room = game.getCurrentRoom();

        if (target.equalsIgnoreCase("all")) {
            // 丢弃全部随身物品
            List<Item> carried = player.getInventory();
            if (carried.isEmpty()) {
                System.out.println("You are not carrying anything.");
                return false;
            }
            for (Item item : carried) {
                room.addItem(item);
            }
            player.removeAllItems();
            System.out.println("You dropped everything you were carrying.");
            return false;
        }

        Item item = player.findItem(target);
        if (item == null) {
            System.out.println("You are not carrying that item.");
            return false;
        }

        player.removeItem(item);
        room.addItem(item);
        System.out.println("You dropped " + item.getDescription() + ".");
        return false;
    }
}
