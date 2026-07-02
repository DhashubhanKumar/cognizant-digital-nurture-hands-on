package com.learning.orm.repository;

import com.learning.orm.model.Associate;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface AssociateRepository extends JpaRepository<Associate, Integer> {

    @Query("SELECT a FROM Associate a LEFT JOIN FETCH a.division d LEFT JOIN FETCH a.competencyList WHERE a.permanent = true")
    List<Associate> getPermanentAssociates();

    @Query("SELECT AVG(a.salary) FROM Associate a")
    double getAvgSalary();

    @Query("SELECT AVG(a.salary) FROM Associate a WHERE a.division.id = :id")
    double getAvgSalaryByDivision(@Param("id") int id);

    @Query(value = "SELECT * FROM associates", nativeQuery = true)
    List<Associate> getAllAssociatesNative();
}
