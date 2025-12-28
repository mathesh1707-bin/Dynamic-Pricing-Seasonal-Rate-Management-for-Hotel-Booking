package com.examly.springapp.service;
import java.util.List;
import com.examly.springapp.model.Room;

public interface RoomService {

    Room add(Room room);
    List<Room> getAll();
    Room getById(int id);
    Room update(int id,Room room);
    List<Room> getByRoomNumber(String roomNumber);
    List<Room> getByCategory(String categoryName);
}