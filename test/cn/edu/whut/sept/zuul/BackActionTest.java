package cn.edu.whut.sept.zuul;

import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

/**
 * {@link BackAction} 的单元测试。
 */
public class BackActionTest
{
    /**
     * 测试在起点执行 back 时的提示。
     */
    @Test
    public void testBackAtStart()
    {
        Game game = new Game();
        String output = OutputCaptor.capture(() ->
                new BackAction().execute(game, new Command("back", null)));

        assertTrue(output.contains("already at the start"));
    }

    /**
     * 测试移动后执行 back 能回到上一个房间。
     */
    @Test
    public void testBackAfterMoving()
    {
        Game game = new Game();
        Room start = game.getCurrentRoom();
        game.moveTo(start.getExit("east"));   // 移动到 theater

        String output = OutputCaptor.capture(() ->
                new BackAction().execute(game, new Command("back", null)));

        assertSame(start, game.getCurrentRoom());
        assertTrue(output.contains("outside"));
    }
}
