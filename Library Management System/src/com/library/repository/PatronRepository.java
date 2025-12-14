package com.library.repository;

import com.library.model.Patron;

import java.util.*;

public class PatronRepository {

    private Map<Integer, Patron> patronStore = new HashMap<>();

    // Add patron
    public void addPatron(Patron patron) {
        patronStore.put(patron.getId(), patron);
    }

    // Get patron by id
    public Patron findById(int id) {
        return patronStore.get(id);
    }

    // Get all patrons
    public List<Patron> findAll() {
        return new ArrayList<>(patronStore.values());
    }

    // Check if patron exists
    public boolean exists(int id) {
        return patronStore.containsKey(id);
    }
}
