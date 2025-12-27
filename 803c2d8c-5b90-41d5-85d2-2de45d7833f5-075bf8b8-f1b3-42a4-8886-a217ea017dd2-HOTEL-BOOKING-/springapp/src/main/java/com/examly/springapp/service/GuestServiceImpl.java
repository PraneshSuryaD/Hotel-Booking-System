package com.examly.springapp.service;

import java.util.*;
import org.springframework.stereotype.Service;
import com.examly.springapp.model.Guest;

@Service
public class GuestServiceImpl implements GuestService {

    private final Map<Integer, Guest> store = new HashMap<>();
    private int id = 1;

    @Override
    public Guest addGuest(Guest guest) {
        guest.setGuestId(id++);
        store.put(guest.getGuestId(), guest);
        return guest;
    }

    @Override
    public List<Guest> getAllGuests() {
        return new ArrayList<>(store.values());
    }

    @Override
    public Guest getGuestById(int id) {
        return store.get(id);
    }

    @Override
    public Guest updateGuest(int id, Guest guest) {
        Guest existing = store.get(id);
        existing.setName(guest.getName());
        existing.setPhone(guest.getPhone());
        existing.setEmail(guest.getEmail());
        return existing;
    }

    @Override
    public List<Guest> getGuestsByPhone(String phone) {
        List<Guest> result = new ArrayList<>();
        for (Guest g : store.values()) {
            if (g.getPhone().equals(phone)) {
                result.add(g);
            }
        }
        return result;
    }

    @Override
    public List<Guest> getGuestsByEmail(String email) {
        List<Guest> result = new ArrayList<>();
        for (Guest g : store.values()) {
            if (g.getEmail().equals(email)) {
                result.add(g);
            }
        }
        return result;
    }
}
