package com.examly.springapp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.examly.springapp.model.Room;
import com.examly.springapp.service.RoomService;

@RestController
@RequestMapping("/api/rooms")
public class RoomController {

    @Autowired
    private RoomService service;

    // ADD ROOM
    @PostMapping
    public ResponseEntity<Room> add(@RequestBody Room room) {
        Room saved = service.add(room);
        return new ResponseEntity<>(saved, HttpStatus.CREATED);
    }

    // GET ALL ROOMS
    @GetMapping
    public ResponseEntity<List<Room>> getAll() {
        return ResponseEntity.ok(service.getAll());
    }

    // GET ROOM BY ID
    @GetMapping("/{id}")
    public ResponseEntity<Room> getById(@PathVariable int id) {
        return ResponseEntity.ok(service.getById(id));
    }

    // UPDATE ROOM
    @PutMapping("/{id}")
    public ResponseEntity<Room> update(
            @PathVariable int id,
            @RequestBody Room room) {

        return ResponseEntity.ok(service.update(id, room));
    }

    // DAY 12 — GET BY ROOM NUMBER
    @GetMapping("/number/{roomNumber}")
    public ResponseEntity<?> getByRoomNumber(@PathVariable String roomNumber) {
        List<Room> rooms = service.getByRoomNumber(roomNumber);
        if (rooms.isEmpty()) {
            return ResponseEntity
                    .status(HttpStatus.NOT_FOUND)
                    .body("No room found with number: " + roomNumber);
        }
        return ResponseEntity.ok(rooms);
    }

    // DAY 12 — GET BY CATEGORY NAME
    @GetMapping("/category/{categoryName}")
    public ResponseEntity<List<Room>> getByCategory(
            @PathVariable String categoryName) {

        return ResponseEntity.ok(service.getByCategory(categoryName));
    }
}
