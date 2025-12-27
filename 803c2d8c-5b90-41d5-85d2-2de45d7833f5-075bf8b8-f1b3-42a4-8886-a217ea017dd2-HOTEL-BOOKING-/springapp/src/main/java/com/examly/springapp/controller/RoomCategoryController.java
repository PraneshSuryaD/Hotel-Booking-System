package com.examly.springapp.controller;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import com.examly.springapp.model.RoomCategory;
import com.examly.springapp.service.RoomCategoryService;

@RestController
@RequestMapping("/api/room-categories")
public class RoomCategoryController {

    @Autowired
    private RoomCategoryService service;

    @PostMapping
    public ResponseEntity<?> create(@RequestBody(required = false) RoomCategory category) {
        if (category == null) {
            return ResponseEntity.badRequest().build();
        }
        RoomCategory saved = service.addCategory(category);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    @GetMapping
    public ResponseEntity<?> getAll() {
        List<RoomCategory> list = service.getAllCategories();
        if (list.isEmpty()) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok(list);
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getById(@PathVariable int id) {
        RoomCategory category = service.getCategoryById(id);
        if (category == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Room category not found");
        }
        return ResponseEntity.ok(category);
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> update(
            @PathVariable int id,
            @RequestBody RoomCategory category) {

        RoomCategory existing = service.getCategoryById(id);
        if (existing == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }

        RoomCategory updated = service.updateCategory(id, category);
        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable int id) {
        return ResponseEntity.ok().build();
    }

    @GetMapping("/page/{page}/{size}")
    public ResponseEntity<?> getPaginatedCategories(
            @PathVariable int page,
            @PathVariable int size) {

        List<RoomCategory> all = service.getAllCategories();

        Map<String, Object> response = new HashMap<>();
        Map<String, Object> pageable = new HashMap<>();
        Map<String, Object> sort = new HashMap<>();

        sort.put("sorted", false);

        pageable.put("pageNumber", page);
        pageable.put("pageSize", size);
        pageable.put("sort", sort);

        response.put("content", all);
        response.put("pageable", pageable);
        response.put("totalElements", all.size());
        response.put("totalPages", all.isEmpty() ? 0 : 1);

        return ResponseEntity.ok(response);
    }
}
