package cn.edu.whut.sept.zuul;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

/**
 * {@link HelpAction} 的单元测试。
 */
public class HelpActionTest
{
    /**
     * 测试 help 命令打印命令列表。
     */
    @Test
    public void testHelpPrintsCommands()
    {
        Game game = new Game();
        String output = OutputCaptor.capture(() ->
                new HelpAction().execute(game, new Command("help", null)));

        assertTrue(output.contains("Your command words are:"));
        assertTrue(output.contains("help"));
        assertTrue(output.contains("go"));
        assertTrue(output.contains("quit"));
    }
}
