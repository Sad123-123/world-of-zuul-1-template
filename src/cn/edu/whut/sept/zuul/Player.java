package cn.edu.whut.sept.zuul;

import java.util.List;
import java.util.ArrayList;

/**
 * 玩家类，表示游戏中的玩家。
 * <p>
 * 保存玩家的姓名、当前所在房间，以及随身携带的物件列表。
 * 玩家随身携带物件的总重量不能超过负重上限 {@link #getMaxWeight()}。
 *
 * @author Michael Kölling and David J. Barnes
 * @version 1.0
 */
public class Player
{
    /** 玩家默认的负重上限（千克）。 */
    public static final double DEFAULT_MAX_WEIGHT = 50.0;

    /** 玩家姓名。 */
    private final String name;
    /** 玩家当前所在的房间。 */
    private Room currentRoom;
    /** 玩家随身携带的物件列表。 */
    private final List<Item> inventory;
    /** 玩家负重上限（千克）。 */
    private double maxWeight;

    /**
     * 构造玩家，指定姓名与起始房间。
     *
     * @param name      玩家姓名
     * @param startRoom 玩家起始所在房间
     */
    public Player(String name, Room startRoom)
    {
        this.name = name;
        this.currentRoom = startRoom;
        this.inventory = new ArrayList<>();
        this.maxWeight = DEFAULT_MAX_WEIGHT;
    }

    /**
     * 返回玩家姓名。
     *
     * @return 玩家姓名
     */
    public String getName()
    {
        return name;
    }

    /**
     * 返回玩家当前所在的房间。
     *
     * @return 当前房间
     */
    public Room getCurrentRoom()
    {
        return currentRoom;
    }

    /**
     * 设置玩家当前所在的房间。
     *
     * @param room 新的当前房间
     */
    public void setCurrentRoom(Room room)
    {
        currentRoom = room;
    }

    /**
     * 返回玩家负重上限（千克）。
     *
     * @return 负重上限
     */
    public double getMaxWeight()
    {
        return maxWeight;
    }

    /**
     * 增加玩家的负重上限（千克），用于吃掉魔法饼干后的能力提升。
     *
     * @param delta 增加的负重上限值
     */
    public void increaseMaxWeight(double delta)
    {
        maxWeight += delta;
    }

    /**
     * 返回玩家随身携带的物件列表。
     *
     * @return 随身物件列表
     */
    public List<Item> getInventory()
    {
        return inventory;
    }

    /**
     * 返回玩家随身携带物件的总重量（千克）。
     *
     * @return 随身物件总重量
     */
    public double getTotalWeight()
    {
        double total = 0.0;
        for (Item item : inventory) {
            total += item.getWeight();
        }
        return total;
    }

    /**
     * 判断玩家是否还能携带指定物件（不超重）。
     *
     * @param item 待携带的物件
     * @return 若携带后总重量不超过上限返回 {@code true}，否则返回 {@code false}
     */
    public boolean canCarry(Item item)
    {
        return getTotalWeight() + item.getWeight() <= maxWeight;
    }

    /**
     * 向玩家的随身物件列表中添加一个物件。
     *
     * @param item 要携带的物件
     */
    public void addItem(Item item)
    {
        inventory.add(item);
    }

    /**
     * 从玩家的随身物件列表中移除一个物件。
     *
     * @param item 要移除的物件
     * @return 若物件存在并成功移除返回 {@code true}，否则返回 {@code false}
     */
    public boolean removeItem(Item item)
    {
        return inventory.remove(item);
    }

    /**
     * 移除玩家随身携带的所有物件。
     */
    public void removeAllItems()
    {
        inventory.clear();
    }

    /**
     * 在玩家的随身物件中按名称查找物件（不区分大小写）。
     *
     * @param name 物件的名称
     * @return 匹配的物件；若不存在返回 {@code null}
     */
    public Item findItem(String name)
    {
        for (Item item : inventory) {
            if (item.getName().equalsIgnoreCase(name)) {
                return item;
            }
        }
        return null;
    }

    /**
     * 返回玩家随身物件的描述信息（含总重量与负重上限），供 {@code items} 命令展示。
     *
     * @return 随身物件的描述字符串
     */
    public String getItemsDescription()
    {
        StringBuilder sb = new StringBuilder("Items carried by " + name
                + " (total weight " + getTotalWeight()
                + " kg, limit " + maxWeight + " kg):");
        if (inventory.isEmpty()) {
            sb.append("\n  (none)");
        } else {
            for (Item item : inventory) {
                sb.append("\n  - ").append(item.getDetail());
            }
        }
        return sb.toString();
    }
}
