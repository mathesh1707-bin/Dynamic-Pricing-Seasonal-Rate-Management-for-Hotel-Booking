package com.examly.springapp.service;
import java.util.List;
import org.springframework.data.domain.Page;
import com.examly.springapp.model.RoomCategory;

public interface RoomCategoryService {

    RoomCategory add(RoomCategory roomCategory);
    List<RoomCategory> getAll();
    RoomCategory getById(int id);
    RoomCategory update(int id,RoomCategory roomCategory);
    void delete(int id);
    Page<RoomCategory> getPaged(int page,int size);
}