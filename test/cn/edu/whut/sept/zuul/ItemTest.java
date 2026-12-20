package cn.edu.whut.sept.zuul;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

/**
 * {@link Item} 类的单元测试。
 */
public class ItemTest
{
    /**
     * 测试物件的名称、描述与重量的存取。
     */
    @Test
    public void testGetters()
    {
        Item item = new Item("sword", "a sharp sword", 5.0);
        assertEquals("sword", item.getName());
        assertEquals("a sharp sword", item.getDescription());
        assertEquals(5.0, item.getWeight(), 0.0001);
    }

    /**
     * 测试物件的展示信息格式。
     */
    @Test
    public void testGetDetail()
    {
        Item item = new Item("cookie", "a magic cookie", 1.0);
        assertEquals("a magic cookie（重量 1.0 kg）", item.getDetail());
    }
}
