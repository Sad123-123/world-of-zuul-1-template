package cn.edu.whut.sept.zuul;

import java.util.Set;
import java.util.List;
import java.util.ArrayList;
import java.util.HashMap;

/**
 * 该类表示迷宫中的一个房间。
 * <p>
 * 每个房间拥有一段文字描述、若干通向相邻房间的出口，以及房间内放置的物件列表。
 * 出口以“方向 → 相邻房间”的键值对形式保存在 {@link HashMap} 中；
 * 物件以 {@link Item} 对象的形式保存在 {@link List} 中，可存放任意数量的物件。
 *
 * @author Michael Kölling and David J. Barnes
 * @version 1.0
 */
public class Room
{
    /** 房间的文字描述。 */
    private String description;
    /** 出口映射：方向字符串 → 相邻房间。 */
    private HashMap<String, Room> exits;
    /** 房间内放置的物件列表。 */
    private List<Item> items;

    /**
     * 构造一个指定描述的房间，并初始化空的出口映射与物件列表。
     *
     * @param description 房间的描述文本
     */
    public Room(String description)
    {
        this.description = description;
        exits = new HashMap<>();
        items = new ArrayList<>();
    }

    /**
     * 为房间登记一个方向的出口。
     *
     * @param direction 方向字符串，例如 {@code "east"}
     * @param neighbor  该方向通向的相邻房间
     */
    public void setExit(String direction, Room neighbor)
    {
        exits.put(direction, neighbor);
    }

    /**
     * 向房间中添加一个物件。
     *
     * @param item 要放置到房间中的物件
     */
    public void addItem(Item item)
    {
        items.add(item);
    }

    /**
     * 从房间中移除一个物件。
     *
     * @param item 要移除的物件
     * @return 若物件存在并成功移除返回 {@code true}，否则返回 {@code false}
     */
    public boolean removeItem(Item item)
    {
        return items.remove(item);
    }

    /**
     * 在房间中按名称查找物件（不区分大小写）。
     *
     * @param name 物件的名称
     * @return 匹配的物件；若不存在返回 {@code null}
     */
    public Item findItem(String name)
    {
        for (Item item : items) {
            if (item.getName().equalsIgnoreCase(name)) {
                return item;
            }
        }
        return null;
    }

    /**
     * 返回房间中所有物件。
     *
     * @return 房间内物件列表
     */
    public List<Item> getItems()
    {
        return items;
    }

    /**
     * 判断房间中是否放置了物件。
     *
     * @return 若房间中有物件返回 {@code true}，否则返回 {@code false}
     */
    public boolean hasItems()
    {
        return !items.isEmpty();
    }

    /**
     * 返回房间中所有物件的总重量。
     *
     * @return 物件总重量（千克）
     */
    public double getTotalWeight()
    {
        double total = 0.0;
        for (Item item : items) {
            total += item.getWeight();
        }
        return total;
    }

    /**
     * 返回房间中所有物件的描述信息，供 {@code look} 命令展示。
     *
     * @return 房间内物件的描述字符串；若无物件则返回相应的提示
     */
    public String getItemsDescription()
    {
        if (items.isEmpty()) {
            return "There are no items in this room.";
        }
        StringBuilder sb = new StringBuilder("Items in this room (total weight " + getTotalWeight() + " kg):");
        for (Item item : items) {
            sb.append("\n  - ").append(item.getDetail());
        }
        return sb.toString();
    }

    /**
     * 返回房间的短描述（仅包含描述文本本身）。
     *
     * @return 房间描述文本
     */
    public String getShortDescription()
    {
        return description;
    }

    /**
     * 返回房间的长描述，包含“你当前在……的位置”以及所有可用的出口列表。
     *
     * @return 房间长描述字符串
     */
    public String getLongDescription()
    {
        return "You are " + description + ".\n" + getExitString();
    }

    /**
     * 拼接并返回所有出口方向的展示字符串，形如 {@code "Exits: east south west"}。
     *
     * @return 出口列表字符串
     */
    private String getExitString()
    {
        String returnString = "Exits:";
        Set<String> keys = exits.keySet();
        for(String exit : keys) {
            returnString += " " + exit;
        }
        return returnString;
    }

    /**
     * 返回指定方向通向的相邻房间。
     *
     * @param direction 方向字符串
     * @return 该方向相邻的房间；若该方向没有出口则返回 {@code null}
     */
    public Room getExit(String direction)
    {
        return exits.get(direction);
    }
}
