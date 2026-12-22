package cn.edu.whut.sept.zuul;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

/**
 * {@link DropAction} 的单元测试。
 */
public class DropActionTest
{
    /**
     * 测试 drop 命令缺少物件名时提示。
     */
    @Test
    public void testDropWithoutName()
    {
        Game game = new Game();
        String output = OutputCaptor.capture(() ->
                new DropAction().execute(game, new Command("drop", null)));

        assertTrue(output.contains("Drop what?"));
    }

    /**
     * 测试 drop 命令丢弃未携带的物件时提示。
     */
    @Test
    public void testDropNonexistent()
    {
        Game game = new Game();
        String output = OutputCaptor.capture(() ->
                new DropAction().execute(game, new Command("drop", "nonexistent")));

        assertTrue(output.contains("not carrying"));
    }

    /**
     * 测试 drop 命令丢弃单件物件（应回到当前房间）。
     */
    @Test
    public void testDropItem()
    {
        Game game = new Game();
        game.getPlayer().addItem(new Item("book", "an old book", 2.0));

        String output = OutputCaptor.capture(() ->
                new DropAction().execute(game, new Command("drop", "book")));

        assertTrue(output.contains("You dropped an old book"));
        assertNull(game.getPlayer().findItem("book"));
        assertNotNull(game.getCurrentRoom().findItem("book"));
    }

    /**
     * 测试 drop all 丢弃全部随身物件。
     */
    @Test
    public void testDropAll()
    {
        Game game = new Game();
        game.getPlayer().addItem(new Item("a", "item a", 1.0));
        game.getPlayer().addItem(new Item("b", "item b", 2.0));

        String output = OutputCaptor.capture(() ->
                new DropAction().execute(game, new Command("drop", "all")));

        assertTrue(output.contains("You dropped everything"));
        assertTrue(game.getPlayer().getInventory().isEmpty());
    }
}
