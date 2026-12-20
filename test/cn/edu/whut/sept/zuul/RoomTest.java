package cn.edu.whut.sept.zuul;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

/**
 * {@link Room} 类的单元测试。
 */
public class RoomTest
{
    /**
     * 测试向房间添加物件并按名称查找（不区分大小写）。
     */
    @Test
    public void testAddAndFindItem()
    {
        Room room = new Room("test room");
        Item item = new Item("book", "an old book", 2.0);
        room.addItem(item);

        assertSame(item, room.findItem("book"));
        assertSame(item, room.findItem("BOOK"));
        assertNull(room.findItem("nonexistent"));
    }

    /**
     * 测试从房间移除物件。
     */
    @Test
    public void testRemoveItem()
    {
        Room room = new Room("test room");
        Item item = new Item("book", "an old book", 2.0);
        room.addItem(item);

        assertTrue(room.removeItem(item));
        assertFalse(room.removeItem(item));
        assertNull(room.findItem("book"));
    }

    /**
     * 测试房间内物件总重量的计算。
     */
    @Test
    public void testGetTotalWeight()
    {
        Room room = new Room("test room");
        room.addItem(new Item("a", "item a", 1.0));
        room.addItem(new Item("b", "item b", 2.5));
        assertEquals(3.5, room.getTotalWeight(), 0.0001);
    }

    /**
     * 测试房间出口的设置与查询。
     */
    @Test
    public void testSetAndGetExit()
    {
        Room room = new Room("test room");
        Room neighbor = new Room("neighbor");
        room.setExit("east", neighbor);

        assertSame(neighbor, room.getExit("east"));
        assertNull(room.getExit("west"));
    }

    /**
     * 测试房间是否含有物件。
     */
    @Test
    public void testHasItems()
    {
        Room room = new Room("test room");
        assertFalse(room.hasItems());
        room.addItem(new Item("a", "item a", 1.0));
        assertTrue(room.hasItems());
    }

    /**
     * 测试空房间的物件描述。
     */
    @Test
    public void testGetItemsDescriptionEmpty()
    {
        Room room = new Room("test room");
        assertEquals("There are no items in this room.", room.getItemsDescription());
    }
}
