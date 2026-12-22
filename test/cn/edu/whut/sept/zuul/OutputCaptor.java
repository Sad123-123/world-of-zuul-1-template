package cn.edu.whut.sept.zuul;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;

/**
 * 测试工具类，用于捕获 {@code System.out} 的输出以便断言。
 */
public final class OutputCaptor
{
    private OutputCaptor()
    {
        // 工具类不可实例化
    }

    /**
     * 执行指定动作并捕获期间写入 {@code System.out} 的全部输出。
     *
     * @param action 需要捕获输出的动作
     * @return 动作执行期间写入标准输出的字符串
     */
    public static String capture(Runnable action)
    {
        ByteArrayOutputStream buffer = new ByteArrayOutputStream();
        PrintStream original = System.out;
        try {
            System.setOut(new PrintStream(buffer, true, StandardCharsets.UTF_8));
            action.run();
        } finally {
            System.setOut(original);
        }
        return new String(buffer.toByteArray(), StandardCharsets.UTF_8);
    }
}
