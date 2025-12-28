package com.examly.springapp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.examly.springapp.model.Room;
import com.examly.springapp.model.RoomCategory;
import com.examly.springapp.service.RoomCategoryService;

@RestController
@RequestMapping("/api/room-categories")
public class RoomCategoryController{
    @Autowired
    private RoomCategoryService service;

    @PostMapping
    public ResponseEntity<RoomCategory> create(@RequestBody RoomCategory roomCategory){
        if(roomCategory==null) {
            return ResponseEntity.badRequest().build();
        }
        RoomCategory save=service.add(roomCategory);
        return new ResponseEntity<>(save,HttpStatus.CREATED);
    }
    @GetMapping()
    public ResponseEntity <List<RoomCategory>> getAll(){
        List<RoomCategory> categories=service.getAll();
        if(categories.isEmpty()){
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok(categories);
    }
    @GetMapping("/{id}")
    public ResponseEntity<?> getById(@PathVariable int id){
        RoomCategory category=service.getById(id);
        if(category==null){
            return ResponseEntity.status(org.springframework.http.HttpStatus.NOT_FOUND).body("Room category not found");
        }
        return ResponseEntity.ok(category);
    }
    @PutMapping("/{id}")
    public ResponseEntity<RoomCategory> update(
    @PathVariable int id,
    @RequestBody RoomCategory roomCategory){
        RoomCategory updated=service.update(id,roomCategory);
        if(updated==null){
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(updated);
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<Void>delete(@PathVariable int id){
        service.delete(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping ("page/{page}/{size}")
    public ResponseEntity<?> getPaged(@PathVariable int page,@PathVariable int size){
        return ResponseEntity.ok(service.getPaged(page, size));
    }

}