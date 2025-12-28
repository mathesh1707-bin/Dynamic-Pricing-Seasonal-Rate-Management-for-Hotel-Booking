package com.examly.springapp.service;
import java.util.List;
import com.examly.springapp.model.Guest;

public interface GuestService {

    Guest add(Guest guest);
    List<Guest> getAll();
    Guest getById(int id);
    Guest update(int id,Guest guest);
    List<Guest> getByPhone(String phone);
    List<Guest> getByEmail(String email);
}