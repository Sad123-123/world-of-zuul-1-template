package cn.edu.whut.sept.zuul;

import java.util.Set;
import java.util.HashMap;

/**
 * 该类表示迷宫中的一个房间。
 * <p>
 * 每个房间拥有一段文字描述，以及若干通向相邻房间的出口。
 * 出口以“方向 → 相邻房间”的键值对形式保存在 {@link HashMap} 中，
 * 方向（如 {@code "east"}、{@code "north"}）作为键，相邻房间对象作为值。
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

    /**
     * 构造一个指定描述的房间，并初始化空的出口映射。
     *
     * @param description 房间的描述文本
     */
    public Room(String description)
    {
        this.description = description;
        exits = new HashMap<>();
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
