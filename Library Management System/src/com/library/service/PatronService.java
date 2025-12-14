package com.library.service;

import com.library.model.Patron;
import com.library.repository.PatronRepository;
import com.library.exceptions.PatronNotFoundException;

import java.util.List;

public class PatronService {

    private final PatronRepository patronRepository;

    public PatronService(PatronRepository patronRepository) {
        this.patronRepository = patronRepository;
    }

    // Add new patron
    public void addPatron(Patron patron) {
        patronRepository.addPatron(patron);
    }

    // Get patron by id
    public Patron getPatronById(int id) {
        Patron patron = patronRepository.findById(id);
        if (patron == null) {
            throw new PatronNotFoundException("Patron not found with id: " + id);
        }
        return patron;
    }

    // Get all patrons
    public List<Patron> getAllPatrons() {
        return patronRepository.findAll();
    }

    // Update patron name
    public void updatePatronName(int id, String newName) {
        Patron patron = getPatronById(id);
    }
}