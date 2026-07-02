package com.learning.orm.service;

import com.learning.orm.model.Division;
import com.learning.orm.repository.DivisionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class DivisionService {

    @Autowired
    private DivisionRepository divisionRepository;

    @Transactional(readOnly = true)
    public Division get(int id) {
        return divisionRepository.findById(id).orElseThrow(() -> new RuntimeException("No division with id: " + id));
    }

    @Transactional
    public void save(Division division) {
        divisionRepository.save(division);
    }
}
