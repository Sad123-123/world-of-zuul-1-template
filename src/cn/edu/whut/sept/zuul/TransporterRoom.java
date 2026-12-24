package cn.edu.whut.sept.zuul;

import java.util.List;

/**
 * 传输房间（TransporterRoom）。
 * <p>
 * 当玩家进入该房间时，会被随机传送到另一个房间。
 *
 * @author Michael Kölling and David J. Barnes
 * @version 1.0
 */
public class TransporterRoom extends Room
{
    /** 世界中所有房间，用于随机选择传送目的地。 */
    private final List<Room> rooms;

    /**
     * 构造传输房间。
     *
     * @param description 房间描述
     * @param rooms       世界中所有房间的列表
     */
    public TransporterRoom(String description, List<Room> rooms)
    {
        super(description);
        this.rooms = rooms;
    }

    /**
     * 随机选择一个传送目的地房间（排除自身）。
     *
     * @return 随机目的地房间
     */
    public Room getRandomDestination()
    {
        Room destination;
        do {
            int index = (int) (Math.random() * rooms.size());
            destination = rooms.get(index);
        } while (destination == this);
        return destination;
    }
}
