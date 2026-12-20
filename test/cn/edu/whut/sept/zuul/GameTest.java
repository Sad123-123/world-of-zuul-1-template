package cn.edu.whut.sept.zuul;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

/**
 * {@link Game} 类的单元测试，重点验证 back 命令的房间历史回退逻辑。
 */
public class GameTest
{
    /**
     * 测试游戏初始房间为 outside。
     */
    @Test
    public void testInitialRoom()
    {
        Game game = new Game();
        assertTrue(game.getCurrentRoom().getShortDescription().contains("outside"));
    }

    /**
     * 测试移动与回退（back）逻辑。
     */
    @Test
    public void testMoveToAndGoBack()
    {
        Game game = new Game();
        Room start = game.getCurrentRoom();
        Room east = start.getExit("east");
        assertNotNull(east);

        // 移动到 east（theater），再回退应回到起点
        game.moveTo(east);
        assertSame(east, game.getCurrentRoom());

        assertTrue(game.goBack());
        assertSame(start, game.getCurrentRoom());
    }

    /**
     * 测试在起点处无法继续回退。
     */
    @Test
    public void testGoBackAtStartFails()
    {
        Game game = new Game();
        assertFalse(game.goBack());
    }

    /**
     * 测试连续移动后逐层回退到起点。
     */
    @Test
    public void testMultiLevelGoBack()
    {
        Game game = new Game();
        Room start = game.getCurrentRoom();
        Room lab = start.getExit("south");      // outside -> lab
        Room office = lab.getExit("east");      // lab -> office
        assertNotNull(lab);
        assertNotNull(office);

        game.moveTo(lab);
        game.moveTo(office);
        assertSame(office, game.getCurrentRoom());

        // 逐层回退：office -> lab -> outside
        assertTrue(game.goBack());
        assertSame(lab, game.getCurrentRoom());
        assertTrue(game.goBack());
        assertSame(start, game.getCurrentRoom());
        assertFalse(game.goBack());
    }
}
