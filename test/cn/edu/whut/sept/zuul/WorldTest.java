package cn.edu.whut.sept.zuul;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

/**
 * {@link World} 类的单元测试。
 */
public class WorldTest
{
    /**
     * 测试起始房间为 outside。
     */
    @Test
    public void testStartRoom()
    {
        World world = new World();
        assertTrue(world.getStartRoom().getShortDescription().contains("outside"));
    }

    /**
     * 测试世界共包含 6 个房间（5 个基础房间 + 1 个传输房间）。
     */
    @Test
    public void testSixRooms()
    {
        World world = new World();
        assertEquals(6, world.getRooms().size());
    }

    /**
     * 测试房间出口连接正确。
     */
    @Test
    public void testRoomConnections()
    {
        World world = new World();
        Room outside = world.getStartRoom();

        assertNotNull(outside.getExit("east"));
        assertNotNull(outside.getExit("south"));
        assertNotNull(outside.getExit("west"));
        assertNull(outside.getExit("north"));

        Room theater = outside.getExit("east");
        assertNotNull(theater);
        assertSame(outside, theater.getExit("west"));
    }

    /**
     * 测试 office 东侧连接传输房间。
     */
    @Test
    public void testTransporterRoomConnected()
    {
        World world = new World();
        Room outside = world.getStartRoom();
        Room lab = outside.getExit("south");
        Room office = lab.getExit("east");

        Room transporter = office.getExit("east");
        assertNotNull(transporter);
        assertTrue(transporter instanceof TransporterRoom);
    }
}
