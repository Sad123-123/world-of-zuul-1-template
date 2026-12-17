package cn.edu.whut.sept.zuul;

/**
 * 游戏中的物件（Item）。
 * <p>
 * 每个物件拥有一段文字描述和一个重量值。物件可以放置在房间中，
 * 供玩家通过 {@code look} 命令查看。
 *
 * @author Michael Kölling and David J. Barnes
 * @version 1.0
 */
public class Item
{
    /** 物件的文字描述。 */
    private final String description;
    /** 物件的重量，单位千克。 */
    private final double weight;

    /**
     * 构造一个指定描述与重量的物件。
     *
     * @param description 物件的描述文本
     * @param weight      物件的重量（千克）
     */
    public Item(String description, double weight)
    {
        this.description = description;
        this.weight = weight;
    }

    /**
     * 返回物件的文字描述。
     *
     * @return 物件描述文本
     */
    public String getDescription()
    {
        return description;
    }

    /**
     * 返回物件的重量。
     *
     * @return 物件重量（千克）
     */
    public double getWeight()
    {
        return weight;
    }

    /**
     * 返回物件的展示信息，包含描述与重量。
     *
     * @return 形如“描述（重量 xx kg）”的字符串
     */
    public String getDetail()
    {
        return description + "（重量 " + weight + " kg）";
    }
}
