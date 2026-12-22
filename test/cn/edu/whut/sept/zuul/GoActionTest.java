package cn.edu.whut.sept.zuul;

import static org.junit.jupiter.api.Assertions.assertNotSame;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

/**
 * {@link GoAction} 的单元测试。
 */
public class GoActionTest
{
    /**
     * 测试 go 命令缺少方向时提示。
     */
    @Test
    public void testGoWithoutDirection()
    {
        Game game = new Game();
        String output = OutputCaptor.capture(() ->
                new GoAction().execute(game, new Command("go", null)));

        assertTrue(output.contains("Go where?"));
    }

    /**
     * 测试 go 命令朝向不存在出口时提示。
     */
    @Test
    public void testGoNoExit()
    {
        Game game = new Game();
        String output = OutputCaptor.capture(() ->
                new GoAction().execute(game, new Command("go", "north")));

        assertTrue(output.contains("There is no door!"));
    }

    /**
     * 测试 go 命令成功移动到相邻房间。
     */
    @Test
    public void testGoMovesToNextRoom()
    {
        Game game = new Game();
        Room start = game.getCurrentRoom();
        String output = OutputCaptor.capture(() ->
                new GoAction().execute(game, new Command("go", "east")));

        assertNotSame(start, game.getCurrentRoom());
        assertTrue(output.contains("lecture theater"));
    }
}
