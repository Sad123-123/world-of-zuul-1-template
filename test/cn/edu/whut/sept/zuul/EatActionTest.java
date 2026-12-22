package cn.edu.whut.sept.zuul;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

/**
 * {@link EatAction} 的单元测试。
 */
public class EatActionTest
{
    /**
     * 测试 eat 命令缺少第二词时提示。
     */
    @Test
    public void testEatWithoutWord()
    {
        Game game = new Game();
        String output = OutputCaptor.capture(() ->
                new EatAction().execute(game, new Command("eat", null)));

        assertTrue(output.contains("Eat what?"));
    }

    /**
     * 测试 eat 非 cookie 物件时提示。
     */
    @Test
    public void testEatNonCookie()
    {
        Game game = new Game();
        String output = OutputCaptor.capture(() ->
                new EatAction().execute(game, new Command("eat", "bread")));

        assertTrue(output.contains("only eat a magic cookie"));
    }

    /**
     * 测试未携带 cookie 时 eat 的提示。
     */
    @Test
    public void testEatCookieWithoutHavingOne()
    {
        Game game = new Game();
        String output = OutputCaptor.capture(() ->
                new EatAction().execute(game, new Command("eat", "cookie")));

        assertTrue(output.contains("don't have a magic cookie"));
    }

    /**
     * 测试成功吃掉 cookie 后负重上限增长。
     */
    @Test
    public void testEatCookie()
    {
        Game game = new Game();
        game.getPlayer().addItem(new Item("cookie", "a magic cookie", 1.0));
        double before = game.getPlayer().getMaxWeight();

        String output = OutputCaptor.capture(() ->
                new EatAction().execute(game, new Command("eat", "cookie")));

        assertTrue(output.contains("You ate the magic cookie"));
        assertEquals(before + 50.0, game.getPlayer().getMaxWeight(), 0.0001);
        assertNull(game.getPlayer().findItem("cookie"));
    }
}
