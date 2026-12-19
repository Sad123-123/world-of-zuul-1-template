package cn.edu.whut.sept.zuul;

import java.util.List;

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
     *
     * @param game    游戏主控对象（用于获取当前房间与玩家）
     * @param command 解析后的命令（本命令不使用第二词）
     * @return 始终返回 {@code false}，不会导致游戏结束
     */
    @Override
    public boolean execute(Game game, Command command)
    {
        Room room = game.getCurrentRoom();
        Player player = game.getPlayer();

        // 当前房间内的物件
        List<Item> roomItems = room.getItems();
        System.out.println("Items in this room (total weight " + room.getTotalWeight() + " kg):");
        if (roomItems.isEmpty()) {
            System.out.println("  (none)");
        } else {
            for (Item item : roomItems) {
                System.out.println("  - " + item.getDetail());
            }
        }

        // 玩家随身携带的物件
        List<Item> carried = player.getInventory();
        System.out.println("Items carried by " + player.getName()
                + " (total weight " + player.getTotalWeight()
                + " kg, limit " + player.getMaxWeight() + " kg):");
        if (carried.isEmpty()) {
            System.out.println("  (none)");
        } else {
            for (Item item : carried) {
                System.out.println("  - " + item.getDetail());
            }
        }
        return false;
    }
}
