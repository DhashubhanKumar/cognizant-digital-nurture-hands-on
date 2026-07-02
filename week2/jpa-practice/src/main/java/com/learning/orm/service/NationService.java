package com.learning.orm.service;

import com.learning.orm.model.Nation;
import com.learning.orm.repository.NationRepository;
import com.learning.orm.service.exception.NationNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.Optional;

@Service
public class NationService {

    @Autowired
    private NationRepository nationRepository;

    @Transactional(readOnly = true)
    public List<Nation> getAllNations() {
        return nationRepository.findAll();
    }

    @Transactional(readOnly = true)
    public Nation getNationByCode(String code) throws NationNotFoundException {
        Optional<Nation> opt = nationRepository.findById(code);
        return opt.orElseThrow(() -> new NationNotFoundException("No nation with code: " + code));
    }

    @Transactional
    public void saveNation(Nation nation) {
        nationRepository.save(nation);
    }

    @Transactional
    public void updateNation(String code, String newName) throws NationNotFoundException {
        Nation nation = getNationByCode(code);
        nation.setName(newName);
        nationRepository.save(nation);
    }

    @Transactional
    public void removeNation(String code) {
        nationRepository.deleteById(code);
    }

    @Transactional(readOnly = true)
    public List<Nation> searchByName(String keyword) {
        return nationRepository.findByNameContainingOrderByNameAsc(keyword);
    }

    @Transactional(readOnly = true)
    public List<Nation> findStartingWith(String letter) {
        return nationRepository.findByNameStartingWith(letter);
    }
}
