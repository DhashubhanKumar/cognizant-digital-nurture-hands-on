package com.learning.orm.service;

import com.learning.orm.model.Competency;
import com.learning.orm.repository.CompetencyRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class CompetencyService {

    @Autowired
    private CompetencyRepository competencyRepository;

    @Transactional(readOnly = true)
    public Competency get(int id) {
        return competencyRepository.findById(id).orElseThrow(() -> new RuntimeException("No competency with id: " + id));
    }

    @Transactional
    public void save(Competency competency) {
        competencyRepository.save(competency);
    }
}
