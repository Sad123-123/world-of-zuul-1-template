package cn.edu.whut.sept.zuul;

import java.util.Scanner;

/**
 * 该类是游戏的输入解析器。
 * <p>
 * 负责从标准输入（{@code System.in}）读取用户输入的一行文本，
 * 将其切分为命令词与第二词，并通过 {@link CommandWords} 校验命令合法性，
 * 最终封装为 {@link Command} 对象返回给游戏主控类 {@link Game}。
 *
 * @author Michael Kölling and David J. Barnes
 * @version 1.0
 */
public class Parser
{
    /** 命令词表，用于校验读取到的命令是否合法。 */
    private CommandWords commands;
    /** 绑定标准输入的读取器。 */
    private Scanner reader;

    /**
     * 构造解析器，初始化命令词表与标准输入读取器。
     */
    public Parser()
    {
        commands = new CommandWords();
        reader = new Scanner(System.in);
    }

    /**
     * 从标准输入读取一行用户输入并解析为命令对象。
     * <p>
     * 解析过程：打印提示符 {@code "> "} → 读取一行输入 → 按空白切分，
     * 取第一个词为命令词、第二个词为第二词。若命令词不合法，
     * 则生成命令词为 {@code null} 的“未知命令”。
     *
     * @return 解析得到的 {@link Command} 对象
     */
    public Command getCommand()
    {
        String inputLine;
        String word1 = null;
        String word2 = null;

        System.out.print("> ");     // 打印输入提示符

        inputLine = reader.nextLine();

        // 使用 Scanner 对输入行按空白字符进行切分
        Scanner tokenizer = new Scanner(inputLine);
        if(tokenizer.hasNext()) {
            word1 = tokenizer.next();   // 第一个词作为命令词
            if(tokenizer.hasNext()) {
                word2 = tokenizer.next();   // 第二个词作为附加参数
            }
        }

        // 若命令词合法，则构造携带命令词与第二词的命令对象；
        // 否则将命令词置为 null，标记为未知命令
        if(commands.isCommand(word1)) {
            return new Command(word1, word2);
        }
        else {
            return new Command(null, word2);
        }
    }

    /**
     * 打印所有合法命令词，供 {@code help} 命令调用。
     */
    public void showCommands()
    {
        commands.showAll();
    }
}
