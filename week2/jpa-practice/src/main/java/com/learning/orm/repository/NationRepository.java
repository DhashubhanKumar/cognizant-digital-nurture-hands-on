package com.learning.orm.repository;

import com.learning.orm.model.Nation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface NationRepository extends JpaRepository<Nation, String> {
    List<Nation> findByNameContainingOrderByNameAsc(String text);
    List<Nation> findByNameStartingWith(String letter);
}
