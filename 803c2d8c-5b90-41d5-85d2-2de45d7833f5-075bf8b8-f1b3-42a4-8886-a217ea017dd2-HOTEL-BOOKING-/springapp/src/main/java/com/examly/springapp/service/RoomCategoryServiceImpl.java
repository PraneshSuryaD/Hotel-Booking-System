package com.examly.springapp.service;

import java.util.*;
import org.springframework.stereotype.Service;
import com.examly.springapp.model.RoomCategory;

@Service
public class RoomCategoryServiceImpl implements RoomCategoryService {

    private final Map<Integer, RoomCategory> store = new HashMap<>();
    private int counter = 1;

    @Override
    public RoomCategory addCategory(RoomCategory category) {
        category.setId(counter++);
        store.put(category.getId(), category);
        return category;
    }

    @Override
    public List<RoomCategory> getAllCategories() {
        return new ArrayList<>(store.values());
    }

    @Override
    public RoomCategory getCategoryById(int id) {
        return store.get(id);
    }

    @Override
    public RoomCategory updateCategory(int id, RoomCategory category) {
        RoomCategory existing = store.get(id);
        existing.setCategoryName(category.getCategoryName());
        return existing;
    }
}
