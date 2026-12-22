package cn.edu.whut.sept.zuul;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

/**
 * {@link LookAction} 的单元测试。
 */
public class LookActionTest
{
    /**
     * 测试 look 命令打印房间描述与物件信息。
     */
    @Test
    public void testLookShowsRoomAndItems()
    {
        Game game = new Game();
        String output = OutputCaptor.capture(() ->
                new LookAction().execute(game, new Command("look", null)));

        assertTrue(output.contains("You are outside"));
        assertTrue(output.contains("Items in this room"));
    }
}
