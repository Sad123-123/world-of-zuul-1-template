package cn.edu.whut.sept.zuul;

/**
 * {@code eat} 命令的具体实现。
 * <p>
 * 吃掉随身携带的 magic cookie（魔法饼干），增长玩家的负重能力。
 *
 * @author Michael Kölling and David J. Barnes
 * @version 1.0
 */
public class EatAction implements CommandAction
{
    /** 魔法饼干的名称，用于命令识别与物件查找。 */
    public static final String COOKIE_NAME = "cookie";
    /** 魔法饼干的描述。 */
    public static final String COOKIE_DESCRIPTION = "a magic cookie";
    /** 魔法饼干的重量（千克）。 */
    public static final double COOKIE_WEIGHT = 1.0;
    /** 吃掉魔法饼干后增加的负重上限（千克）。 */
    private static final double CAPACITY_INCREASE = 50.0;

    /**
     * 执行 {@code eat} 命令。
     * <p>
     * 仅当第二词为 {@code cookie} 且玩家随身携带 magic cookie 时有效；
     * 吃掉后移除饼干并增加玩家的负重上限。
     *
     * @param game    游戏主控对象（用于获取玩家）
     * @param command 解析后的命令，第二词应为 {@code cookie}
     * @return 始终返回 {@code false}，不会导致游戏结束
     */
    @Override
    public boolean execute(Game game, Command command)
    {
        if(!command.hasSecondWord()) {
            System.out.println("Eat what?");
            return false;
        }

        if (!command.getSecondWord().equalsIgnoreCase(COOKIE_NAME)) {
            System.out.println("You can only eat a magic cookie.");
            return false;
        }

        Player player = game.getPlayer();
        Item cookie = player.findItem(COOKIE_NAME);
        if (cookie == null) {
            System.out.println("You don't have a magic cookie to eat.");
            return false;
        }

        player.removeItem(cookie);
        player.increaseMaxWeight(CAPACITY_INCREASE);
        System.out.println("You ate the magic cookie! Your carrying capacity is now "
                + player.getMaxWeight() + " kg.");
        return false;
    }
}
