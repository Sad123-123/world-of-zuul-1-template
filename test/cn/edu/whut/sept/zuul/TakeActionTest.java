package cn.edu.whut.sept.zuul;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

/**
 * {@link TakeAction} 的单元测试。
 */
public class TakeActionTest
{
    /**
     * 测试 take 命令缺少物件名时提示。
     */
    @Test
    public void testTakeWithoutName()
    {
        Game game = new Game();
        String output = OutputCaptor.capture(() ->
                new TakeAction().execute(game, new Command("take", null)));

        assertTrue(output.contains("Take what?"));
    }

    /**
     * 测试 take 命令拾取不存在的物件时提示。
     */
    @Test
    public void testTakeNonexistent()
    {
        Game game = new Game();
        String output = OutputCaptor.capture(() ->
                new TakeAction().execute(game, new Command("take", "nonexistent")));

        assertTrue(output.contains("no such item"));
    }

    /**
     * 测试 take 命令成功拾取物件。
     */
    @Test
    public void testTakeItem()
    {
        Game game = new Game();
        String output = OutputCaptor.capture(() ->
                new TakeAction().execute(game, new Command("take", "sign")));

        assertTrue(output.contains("You took a university sign"));
        assertNotNull(game.getPlayer().findItem("sign"));
    }

    /**
     * 测试 take 命令拾取超重物件时拒绝（40 + 25 &gt; 50）。
     */
    @Test
    public void testTakeTooHeavy()
    {
        Game game = new Game();
        game.getPlayer().addItem(new Item("dummy", "a dummy item", 40.0));

        String output = OutputCaptor.capture(() ->
                new TakeAction().execute(game, new Command("take", "bench")));

        assertTrue(output.contains("cannot carry"));
        assertNull(game.getPlayer().findItem("bench"));
    }
}
