package cn.edu.whut.sept.zuul;

/**
 * 该类维护游戏中所有合法的命令词，并提供命令校验与命令列表展示功能。
 * <p>
 * 合法命令词集中保存在 {@link #validCommands} 数组中。当游戏需要支持新命令时，
 * 需要在此处登记新的命令词，并在 {@link Game#processCommand(Command)} 中
 * 增加相应的分发逻辑（该设计将在后续任务中重构为命令模式）。
 *
 * @author Michael Kölling and David J. Barnes
 * @version 1.0
 */
public class CommandWords
{
    /** 游戏中所有合法的命令词数组。 */
    private static final String[] validCommands = {
            "go", "quit", "help"
    };

    /**
     * 构造命令词表。
     * <p>
     * 当前无需额外初始化，命令词由静态数组 {@link #validCommands} 提供。
     */
    public CommandWords()
    {
        // nothing to do at the moment...
    }

    /**
     * 判断给定的字符串是否为合法命令词。
     * <p>
     * 通过线性遍历 {@link #validCommands} 与目标字符串进行相等比较。
     *
     * @param aString 待校验的字符串
     * @return 若该字符串是合法命令词返回 {@code true}，否则返回 {@code false}
     */
    public boolean isCommand(String aString)
    {
        for(int i = 0; i < validCommands.length; i++) {
            if(validCommands[i].equals(aString))
                return true;
        }
        return false;
    }

    /**
     * 在终端打印所有合法的命令词，用于 {@code help} 命令的展示。
     */
    public void showAll()
    {
        for(String command: validCommands) {
            System.out.print(command + "  ");
        }
        System.out.println();
    }
}
