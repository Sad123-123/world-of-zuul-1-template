package cn.edu.whut.sept.zuul;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

/**
 * {@link ItemsAction} 的单元测试。
 */
public class ItemsActionTest
{
    /**
     * 测试 items 命令打印房间物件与随身物件。
     */
    @Test
    public void testItemsShowsRoomAndCarried()
    {
        Game game = new Game();
        String output = OutputCaptor.capture(() ->
                new ItemsAction().execute(game, new Command("items", null)));

        assertTrue(output.contains("Items in this room"));
        assertTrue(output.contains("Items carried by"));
    }
}
