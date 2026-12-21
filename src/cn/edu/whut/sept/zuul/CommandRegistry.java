package cn.edu.whut.sept.zuul;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 * 命令注册表，维护“命令词 → 命令对象”的映射。
 * <p>
 * 该类取代原先 {@code CommandWords} 中命令词数组的职责：既负责命令合法性校验，
 * 也负责按命令词查找对应的 {@link CommandAction}。新增命令时，只需在此处登记
 * 新的命令词与对应的命令对象即可，无需改动 {@link Game} 的命令分派逻辑。
 *
 * @author Michael Kölling and David J. Barnes
 * @version 1.0
 */
public class CommandRegistry
{
    /** 命令词到命令对象的映射。 */
    private final Map<String, CommandAction> actions;

    /**
     * 构造空的命令注册表。
     */
    public CommandRegistry()
    {
        actions = new LinkedHashMap<>();
    }

    /**
     * 登记一个命令词及其对应的命令对象。
     *
     * @param commandWord 命令词
     * @param action      该命令词对应的命令对象
     */
    public void register(String commandWord, CommandAction action)
    {
        actions.put(commandWord, action);
    }

    /**
     * 返回指定命令词对应的命令对象。
     *
     * @param commandWord 命令词
     * @return 对应的命令对象；若未登记该命令词则返回 {@code null}
     */
    public CommandAction getAction(String commandWord)
    {
        return actions.get(commandWord);
    }

    /**
     * 判断给定的字符串是否为已登记的命令词。
     *
     * @param word 待校验的字符串
     * @return 若已登记返回 {@code true}，否则返回 {@code false}
     */
    public boolean isCommand(String word)
    {
        return actions.containsKey(word);
    }

    /**
     * 打印所有已登记的命令词，用于 {@code help} 命令的展示。
     */
    public void showAll()
    {
        for (String commandWord : actions.keySet()) {
            System.out.print(commandWord + "  ");
        }
        System.out.println();
    }
}
