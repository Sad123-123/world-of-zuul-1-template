package cn.edu.whut.sept.zuul;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

/**
 * {@link CommandRegistry} 类的单元测试。
 */
public class CommandRegistryTest
{
    /**
     * 测试命令的登记与查找。
     */
    @Test
    public void testRegisterAndGetAction()
    {
        CommandRegistry registry = new CommandRegistry();
        CommandAction action = new LookAction();
        registry.register("look", action);

        assertSame(action, registry.getAction("look"));
    }

    /**
     * 测试查找未登记命令返回 null。
     */
    @Test
    public void testGetActionUnknown()
    {
        CommandRegistry registry = new CommandRegistry();
        assertNull(registry.getAction("unknown"));
    }

    /**
     * 测试命令词合法性校验。
     */
    @Test
    public void testIsCommand()
    {
        CommandRegistry registry = new CommandRegistry();
        registry.register("go", new GoAction());

        assertTrue(registry.isCommand("go"));
        assertFalse(registry.isCommand("quit"));
    }

    /**
     * 测试登记多个命令后各命令互不干扰。
     */
    @Test
    public void testMultipleCommands()
    {
        CommandRegistry registry = new CommandRegistry();
        CommandAction go = new GoAction();
        CommandAction quit = new QuitAction();
        registry.register("go", go);
        registry.register("quit", quit);

        assertEquals(go, registry.getAction("go"));
        assertEquals(quit, registry.getAction("quit"));
    }
}
