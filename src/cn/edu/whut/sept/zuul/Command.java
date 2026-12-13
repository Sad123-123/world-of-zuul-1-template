package cn.edu.whut.sept.zuul;

/**
 * 该类表示一条游戏命令。
 * <p>
 * 命令由解析器 {@link Parser} 从用户输入中生成，包含两个部分：
 * <ul>
 *     <li>命令词（commandWord）：例如 {@code "go"}、{@code "quit"}、{@code "help"}；</li>
 *     <li>第二词（secondWord）：命令的附加参数，例如 {@code "go east"} 中的 {@code "east"}。</li>
 * </ul>
 * 当命令词无法被识别时，{@link Parser} 会将命令词置为 {@code null}，
 * 此时可通过 {@link #isUnknown()} 判断。
 *
 * @author Michael Kölling and David J. Barnes
 * @version 1.0
 */
public class Command
{
    /** 命令词，即命令的第一个单词。 */
    private String commandWord;
    /** 命令的第二词，作为命令的附加参数，可能为 {@code null}。 */
    private String secondWord;

    /**
     * 构造一条命令。
     *
     * @param firstWord  命令词；若为 {@code null} 表示无法识别的命令
     * @param secondWord 第二词；可为 {@code null}
     */
    public Command(String firstWord, String secondWord)
    {
        commandWord = firstWord;
        this.secondWord = secondWord;
    }

    /**
     * 返回该命令的命令词。
     *
     * @return 命令词；若命令无法识别则为 {@code null}
     */
    public String getCommandWord()
    {
        return commandWord;
    }

    /**
     * 返回该命令的第二词。
     *
     * @return 第二词；若命令不携带附加参数则为 {@code null}
     */
    public String getSecondWord()
    {
        return secondWord;
    }

    /**
     * 判断该命令是否为无法识别的命令。
     * <p>
     * 当解析器无法将用户输入的首词匹配到任何合法命令时，
     * 生成的命令词为 {@code null}，即未知命令。
     *
     * @return 若命令词为 {@code null} 返回 {@code true}，否则返回 {@code false}
     */
    public boolean isUnknown()
    {
        return (commandWord == null);
    }

    /**
     * 判断该命令是否携带第二词。
     *
     * @return 若第二词不为 {@code null} 返回 {@code true}，否则返回 {@code false}
     */
    public boolean hasSecondWord()
    {
        return (secondWord != null);
    }
}
