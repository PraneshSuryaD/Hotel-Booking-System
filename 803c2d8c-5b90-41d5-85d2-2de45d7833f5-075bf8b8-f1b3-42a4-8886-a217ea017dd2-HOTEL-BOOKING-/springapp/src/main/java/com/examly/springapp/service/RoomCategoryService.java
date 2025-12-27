package com.examly.springapp.service;

import java.util.List;
import com.examly.springapp.model.RoomCategory;

public interface RoomCategoryService {

    RoomCategory addCategory(RoomCategory category);
    List<RoomCategory> getAllCategories();
    RoomCategory getCategoryById(int id);
    RoomCategory updateCategory(int id, RoomCategory category);
}
