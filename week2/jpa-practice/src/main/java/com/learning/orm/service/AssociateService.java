package com.learning.orm.service;

import com.learning.orm.model.Associate;
import com.learning.orm.repository.AssociateRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
public class AssociateService {

    @Autowired
    private AssociateRepository associateRepository;

    @Transactional(readOnly = true)
    public Associate findById(int id) {
        return associateRepository.findById(id).orElseThrow(() -> new RuntimeException("No associate with id: " + id));
    }

    @Transactional
    public void save(Associate associate) {
        associateRepository.save(associate);
    }

    @Transactional(readOnly = true)
    public List<Associate> getPermanentAssociates() {
        return associateRepository.getPermanentAssociates();
    }

    @Transactional(readOnly = true)
    public double getAverageSalary() {
        return associateRepository.getAvgSalary();
    }

    @Transactional(readOnly = true)
    public double getAverageSalaryByDivision(int divisionId) {
        return associateRepository.getAvgSalaryByDivision(divisionId);
    }

    @Transactional(readOnly = true)
    public List<Associate> getAllAssociatesNative() {
        return associateRepository.getAllAssociatesNative();
    }
}
