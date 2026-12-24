package cn.edu.whut.sept.zuul;

/**
 * {@code go} 命令的具体实现。
 * <p>
 * 使玩家向指定方向移动：若该方向存在出口则进入相邻房间并打印其描述，
 * 否则打印对应的错误提示。若进入的是 {@link TransporterRoom}，则会被随机
 * 传送到另一个房间。
 *
 * @author Michael Kölling and David J. Barnes
 * @version 1.0
 */
public class GoAction implements CommandAction
{
    /**
     * 执行 {@code go} 命令。
     * <p>
     * 处理流程：校验第二词（方向）→ 获取当前房间在该方向的出口 →
     * 若出口不存在则提示无门，否则切换到相邻房间；若目标为传输房间，
     * 则随机传送到另一个房间。
     *
     * @param game    游戏主控对象（用于读写当前房间）
     * @param command 解析后的命令，第二词为移动方向
     * @return 始终返回 {@code false}，不会导致游戏结束
     */
    @Override
    public boolean execute(Game game, Command command)
    {
        if(!command.hasSecondWord()) {
            // 命令没有携带方向，无法确定去向
            System.out.println("Go where?");
            return false;
        }

        String direction = command.getSecondWord();

        // 尝试离开当前房间，获取目标方向的相邻房间
        Room nextRoom = game.getCurrentRoom().getExit(direction);

        if (nextRoom == null) {
            // 该方向没有出口
            System.out.println("There is no door!");
        }
        else {
            // 移动成功，切换当前房间
            game.moveTo(nextRoom);

            if (nextRoom instanceof TransporterRoom) {
                // 进入传输房间，随机传送到另一个房间
                TransporterRoom transporter = (TransporterRoom) nextRoom;
                Room destination = transporter.getRandomDestination();
                game.moveTo(destination);
                System.out.println("You were teleported to a random location!");
                System.out.println(destination.getLongDescription());
            }
            else {
                System.out.println(nextRoom.getLongDescription());
            }
        }
        return false;
    }
}
