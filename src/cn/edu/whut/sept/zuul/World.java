package cn.edu.whut.sept.zuul;

import java.util.List;
import java.util.ArrayList;

/**
 * 游戏世界，负责创建所有房间、连接房间出口、布置物件，并维护房间集合。
 * <p>
 * 将原本集中在 {@link Game} 中的世界构建逻辑独立出来，使 {@link Game} 专注于
 * 游戏主循环与命令分派，符合单一职责原则。
 *
 * @author Michael Kölling and David J. Barnes
 * @version 1.0
 */
public class World
{
    /** 世界中的所有房间。 */
    private final List<Room> rooms;
    /** 玩家起始房间。 */
    private final Room startRoom;

    /**
     * 构造游戏世界，创建并连接所有房间、布置物件。
     */
    public World()
    {
        rooms = new ArrayList<>();
        startRoom = buildRooms();
    }

    /**
     * 返回玩家起始房间。
     *
     * @return 起始房间
     */
    public Room getStartRoom()
    {
        return startRoom;
    }

    /**
     * 返回世界中的所有房间。
     *
     * @return 房间列表
     */
    public List<Room> getRooms()
    {
        return rooms;
    }

    /**
     * 创建并连接所有房间，布置物件，随机放置 magic cookie，并加入传输房间。
     *
     * @return 起始房间
     */
    private Room buildRooms()
    {
        // 创建 5 个基础房间
        Room outside = createRoom("outside the main entrance of the university");
        Room theater = createRoom("in a lecture theater");
        Room pub = createRoom("in the campus pub");
        Room lab = createRoom("in a computing lab");
        Room office = createRoom("in the computing admin office");

        // 向房间中放置物件
        outside.addItem(new Item("sign", "a university sign", 10.0));
        outside.addItem(new Item("bench", "a wooden bench", 25.0));
        theater.addItem(new Item("projector", "a projector", 12.0));
        pub.addItem(new Item("beer", "a pint of beer", 0.5));
        pub.addItem(new Item("stool", "a bar stool", 5.0));
        lab.addItem(new Item("computer", "a computer", 8.0));
        lab.addItem(new Item("keyboard", "a keyboard", 1.0));
        office.addItem(new Item("cabinet", "a filing cabinet", 40.0));

        // 随机选择一个基础房间放置 magic cookie（传输房间尚未加入，避免饼干落在传输房间）
        int cookieIndex = (int) (Math.random() * rooms.size());
        rooms.get(cookieIndex).addItem(new Item(EatAction.COOKIE_NAME,
                EatAction.COOKIE_DESCRIPTION, EatAction.COOKIE_WEIGHT));

        // 创建传输房间并加入世界
        TransporterRoom transporter = new TransporterRoom("in a strange transporter room", rooms);
        rooms.add(transporter);

        // 初始化各房间的出口（含传输房间）
        outside.setExit("east", theater);
        outside.setExit("south", lab);
        outside.setExit("west", pub);

        theater.setExit("west", outside);

        pub.setExit("east", outside);

        lab.setExit("north", outside);
        lab.setExit("east", office);

        office.setExit("west", lab);
        office.setExit("east", transporter);

        transporter.setExit("west", office);

        return outside;  // 游戏从 outside 房间开始
    }

    /**
     * 创建房间并登记到房间集合中。
     *
     * @param description 房间描述
     * @return 新创建的房间
     */
    private Room createRoom(String description)
    {
        Room room = new Room(description);
        rooms.add(room);
        return room;
    }
}
