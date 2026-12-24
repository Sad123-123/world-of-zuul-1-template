package cn.edu.whut.sept.zuul;

import static org.junit.jupiter.api.Assertions.assertFalse;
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

    /**
     * 测试进入传输房间后被随机传送到其他房间。
     */
    @Test
    public void testGoIntoTransporterTeleports()
    {
        Game game = new Game();
        // 导航到 office（office 东侧是传输房间）
        game.moveTo(game.getCurrentRoom().getExit("south"));   // outside -> lab
        game.moveTo(game.getCurrentRoom().getExit("east"));    // lab -> office

        String output = OutputCaptor.capture(() ->
                new GoAction().execute(game, new Command("go", "east")));

        assertTrue(output.contains("teleported"));
        assertFalse(game.getCurrentRoom() instanceof TransporterRoom);
    }
}
