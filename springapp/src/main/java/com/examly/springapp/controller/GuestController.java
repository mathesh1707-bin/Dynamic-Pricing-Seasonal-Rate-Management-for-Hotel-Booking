package com.examly.springapp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.examly.springapp.model.Guest;
import com.examly.springapp.service.GuestService;

@RestController
@RequestMapping("/api/guests")
public class GuestController {

    @Autowired
    private GuestService service;

    // ADD GUEST
    @PostMapping
    public ResponseEntity<Guest> add(@RequestBody Guest guest) {
        Guest saved = service.add(guest);
        return new ResponseEntity<>(saved, HttpStatus.CREATED);
    }

    // GET ALL GUESTS
    @GetMapping
    public ResponseEntity<List<Guest>> getAll() {
        return ResponseEntity.ok(service.getAll());
    }

    // GET GUEST BY ID
    @GetMapping("/{id}")
    public ResponseEntity<Guest> getById(@PathVariable int id) {
        return ResponseEntity.ok(service.getById(id));
    }

    // UPDATE GUEST
    @PutMapping("/{id}")
    public ResponseEntity<Guest> update(
            @PathVariable int id,
            @RequestBody Guest guest) {

        return ResponseEntity.ok(service.update(id, guest));
    }

    // DAY 11 — GET BY PHONE
    @GetMapping("/phone/{phone}")
    public ResponseEntity<?> getByPhone(@PathVariable String phone) {
        List<Guest> guests = service.getByPhone(phone);
        if (guests.isEmpty()) {
            return ResponseEntity
                    .status(HttpStatus.NO_CONTENT)
                    .body("No guest found with phone: " + phone);
        }
        return ResponseEntity.ok(guests);
    }

    // DAY 12 — GET BY EMAIL
    @GetMapping("/email/{email}")
    public ResponseEntity<List<Guest>> getByEmail(@PathVariable String email) {
        return ResponseEntity.ok(service.getByEmail(email));
    }
}
