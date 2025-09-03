package org.example.utils;

import org.example.Models.Room;
import org.example.Models.RoomStatus;

import java.lang.reflect.Array;
import java.time.LocalDateTime;
import java.util.List;

public class LoadInitialInfo {

    public static void loadInfo(List<Room> roomsList){
        roomsList.add(new Room(101L, 2, 1, RoomStatus.AVAILABLE, null, null));
        roomsList.add(new Room(102L, 1, 1, RoomStatus.OCCUPIED, LocalDateTime.now(), LocalDateTime.now().plusDays(1)));
        roomsList.add(new Room(201L, 3, 2, RoomStatus.AVAILABLE, null, null));
    }


}
