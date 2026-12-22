package cn.edu.whut.sept.zuul;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

/**
 * {@link QuitAction} 的单元测试。
 */
public class QuitActionTest
{
    /**
     * 测试 quit 命令（无第二词）返回退出信号。
     */
    @Test
    public void testQuitReturnsTrue()
    {
        Game game = new Game();
        assertTrue(new QuitAction().execute(game, new Command("quit", null)));
    }

    /**
     * 测试 quit 命令携带第二词时提示且不退出。
     */
    @Test
    public void testQuitWithSecondWord()
    {
        Game game = new Game();
        String output = OutputCaptor.capture(() -> {
            boolean result = new QuitAction().execute(game, new Command("quit", "now"));
            assertFalse(result);
        });

        assertTrue(output.contains("Quit what?"));
    }
}
