package com.examly.springapp.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.RoomCategory;
import com.examly.springapp.repository.RoomCategoryRepo;

@Service
public class RoomCategoryServiceImpl implements RoomCategoryService{
    @Autowired
    private RoomCategoryRepo repo;

    @Override
    public RoomCategory add(RoomCategory roomCategory){
        return repo.save(roomCategory);
    }
    @Override
    public List<RoomCategory> getAll(){
        return repo.findAll();
    }
    @Override
    public RoomCategory getById(int id){
        return repo.findById(id).orElse(null);
    }
    @Override
    public RoomCategory update(int id,RoomCategory category){
        RoomCategory existing = repo.findById(id).orElse(null);
        if(existing == null) return null;
        existing.setCategoryName(category.getCategoryName());
        return repo.save(existing);
    }
    @Override
    public void delete(int id){
        repo.deleteById(id);
    }
    @Override
    public Page<RoomCategory> getPaged(int page,int size){
        return repo.findAll(PageRequest.of(page,size));
    }


}