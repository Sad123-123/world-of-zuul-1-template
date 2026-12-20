package cn.edu.whut.sept.zuul;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

/**
 * {@link Command} 类的单元测试。
 */
public class CommandTest
{
    /**
     * 测试命令词与第二词的存取。
     */
    @Test
    public void testGetters()
    {
        Command command = new Command("go", "east");
        assertEquals("go", command.getCommandWord());
        assertEquals("east", command.getSecondWord());
    }

    /**
     * 测试未知命令的判断。
     */
    @Test
    public void testIsUnknown()
    {
        assertTrue(new Command(null, null).isUnknown());
        assertFalse(new Command("go", null).isUnknown());
    }

    /**
     * 测试是否携带第二词。
     */
    @Test
    public void testHasSecondWord()
    {
        assertTrue(new Command("go", "east").hasSecondWord());
        assertFalse(new Command("go", null).hasSecondWord());
    }
}
