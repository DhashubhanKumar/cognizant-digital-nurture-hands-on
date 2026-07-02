package com.learning.orm.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import java.util.Set;

@Entity
@Table(name = "competencies")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Competency {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "comp_id")
    private int id;

    @Column(name = "comp_name")
    private String name;

    @ManyToMany(mappedBy = "competencyList")
    private Set<Associate> associateList;

    @Override
    public String toString() {
        return "Competency [id=" + id + ", name=" + name + "]";
    }
}
