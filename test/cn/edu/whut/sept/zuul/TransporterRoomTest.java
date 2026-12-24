package cn.edu.whut.sept.zuul;

import static org.junit.jupiter.api.Assertions.assertNotSame;

import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.Test;

/**
 * {@link TransporterRoom} 类的单元测试。
 */
public class TransporterRoomTest
{
    /**
     * 测试随机传送目的地始终排除自身。
     */
    @Test
    public void testGetRandomDestinationExcludesSelf()
    {
        List<Room> rooms = new ArrayList<>();
        TransporterRoom transporter = new TransporterRoom("transporter", rooms);
        rooms.add(transporter);
        rooms.add(new Room("room1"));
        rooms.add(new Room("room2"));

        for (int i = 0; i < 100; i++) {
            assertNotSame(transporter, transporter.getRandomDestination());
        }
    }
}
