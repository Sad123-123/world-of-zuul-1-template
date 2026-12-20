package cn.edu.whut.sept.zuul;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

/**
 * {@link Player} 类的单元测试。
 */
public class PlayerTest
{
    /**
     * 测试玩家的初始状态。
     */
    @Test
    public void testInitialState()
    {
        Room room = new Room("test room");
        Player player = new Player("Alice", room);

        assertEquals("Alice", player.getName());
        assertSame(room, player.getCurrentRoom());
        assertEquals(Player.DEFAULT_MAX_WEIGHT, player.getMaxWeight(), 0.0001);
        assertEquals(0.0, player.getTotalWeight(), 0.0001);
        assertTrue(player.getInventory().isEmpty());
    }

    /**
     * 测试随身物件总重量的计算。
     */
    @Test
    public void testAddItemAndTotalWeight()
    {
        Player player = new Player("Alice", new Room("r"));
        player.addItem(new Item("a", "item a", 3.0));
        player.addItem(new Item("b", "item b", 4.0));
        assertEquals(7.0, player.getTotalWeight(), 0.0001);
    }

    /**
     * 测试单件物件是否超重的判断。
     */
    @Test
    public void testCanCarry()
    {
        Player player = new Player("Alice", new Room("r"));
        assertTrue(player.canCarry(new Item("light", "light item", 10.0)));
        assertFalse(player.canCarry(new Item("heavy", "heavy item", 60.0)));
    }

    /**
     * 测试累计重量是否超重的判断（关键：40 + 25 &gt; 50）。
     */
    @Test
    public void testCanCarryCumulative()
    {
        Player player = new Player("Alice", new Room("r"));
        player.addItem(new Item("a", "item a", 40.0));
        // 40 + 25 = 65 > 50，应超重
        assertFalse(player.canCarry(new Item("b", "item b", 25.0)));
        // 40 + 10 = 50 <= 50，未超重
        assertTrue(player.canCarry(new Item("c", "item c", 10.0)));
    }

    /**
     * 测试吃掉魔法饼干后负重上限的增长。
     */
    @Test
    public void testIncreaseMaxWeight()
    {
        Player player = new Player("Alice", new Room("r"));
        player.increaseMaxWeight(50.0);
        assertEquals(100.0, player.getMaxWeight(), 0.0001);
        assertTrue(player.canCarry(new Item("heavy", "heavy item", 60.0)));
    }

    /**
     * 测试移除单个随身物件。
     */
    @Test
    public void testRemoveItem()
    {
        Player player = new Player("Alice", new Room("r"));
        Item item = new Item("a", "item a", 1.0);
        player.addItem(item);

        assertTrue(player.removeItem(item));
        assertFalse(player.removeItem(item));
        assertEquals(0.0, player.getTotalWeight(), 0.0001);
    }

    /**
     * 测试丢弃全部随身物件。
     */
    @Test
    public void testRemoveAllItems()
    {
        Player player = new Player("Alice", new Room("r"));
        player.addItem(new Item("a", "item a", 1.0));
        player.addItem(new Item("b", "item b", 2.0));
        player.removeAllItems();

        assertTrue(player.getInventory().isEmpty());
        assertEquals(0.0, player.getTotalWeight(), 0.0001);
    }

    /**
     * 测试在随身物件中按名称查找（不区分大小写）。
     */
    @Test
    public void testFindItem()
    {
        Player player = new Player("Alice", new Room("r"));
        Item cookie = new Item("cookie", "a magic cookie", 1.0);
        player.addItem(cookie);

        assertSame(cookie, player.findItem("cookie"));
        assertSame(cookie, player.findItem("COOKIE"));
        assertNull(player.findItem("nonexistent"));
    }
}
