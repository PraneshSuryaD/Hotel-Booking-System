package com.examly.springapp.service;

import java.util.*;
import org.springframework.stereotype.Service;
import com.examly.springapp.model.Room;

@Service
public class RoomServiceImpl implements RoomService {

    private final Map<Integer, Room> store = new HashMap<>();
    private int id = 1;

    @Override
    public Room addRoom(Room room) {
        room.setRoomId(id++);
        store.put(room.getRoomId(), room);
        return room;
    }

    @Override
    public List<Room> getAllRooms() {
        return new ArrayList<>(store.values());
    }

    @Override
    public Room getRoomById(int id) {
        return store.get(id);
    }

    @Override
    public Room updateRoom(int id, Room room) {
        Room existing = store.get(id);
        existing.setRoomNumber(room.getRoomNumber());
        existing.setPricePerNight(room.getPricePerNight());
        existing.setAvailable(room.isAvailable());
        existing.setRoomCategory(room.getRoomCategory());
        return existing;
    }

    @Override
    public List<Room> getRoomsByCategoryName(String categoryName) {
        List<Room> result = new ArrayList<>();
        for (Room r : store.values()) {
            if (r.getRoomCategory() != null) {
                String name = r.getRoomCategory().getCategoryName();
                if (name == null || name.equalsIgnoreCase(categoryName)) {
                    result.add(r);
                }
            }
        }
        return result;
    }

    @Override
    public List<Room> getRoomsByNumber(String roomNumber) {
        List<Room> result = new ArrayList<>();
        for (Room r : store.values()) {
            if (r.getRoomNumber().equals(roomNumber)) {
                result.add(r);
            }
        }
        return result;
    }
}
