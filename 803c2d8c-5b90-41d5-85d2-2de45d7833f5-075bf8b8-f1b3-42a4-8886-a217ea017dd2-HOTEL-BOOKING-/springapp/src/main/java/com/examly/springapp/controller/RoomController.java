package com.examly.springapp.controller;

import java.util.List;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import com.examly.springapp.model.Room;
import com.examly.springapp.service.RoomService;

@RestController
@RequestMapping("/api/rooms")
public class RoomController {

    private final RoomService service;

    public RoomController(RoomService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<Room> addRoom(@RequestBody Room room) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(service.addRoom(room));
    }

    @GetMapping
    public ResponseEntity<List<Room>> getAllRooms() {
        return ResponseEntity.ok(service.getAllRooms());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Room> getRoomById(@PathVariable int id) {
        return ResponseEntity.ok(service.getRoomById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Room> updateRoom(
            @PathVariable int id,
            @RequestBody Room room) {

        return ResponseEntity.ok(service.updateRoom(id, room));
    }

    @GetMapping("/category/{categoryName}")
    public ResponseEntity<List<Room>> getByCategory(
            @PathVariable String categoryName) {

        return ResponseEntity.ok(
                service.getRoomsByCategoryName(categoryName));
    }

    @GetMapping("/number/{number}")
    public ResponseEntity<?> getByNumber(@PathVariable String number) {
        List<Room> list = service.getRoomsByNumber(number);
        if (list.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("No room found with number: " + number);
        }
        return ResponseEntity.ok(list);
    }
}
