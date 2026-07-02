package com.learning.orm.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import java.util.Set;

@Entity
@Table(name = "divisions")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Division {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "div_id")
    private int id;

    @Column(name = "div_name")
    private String name;

    @OneToMany(mappedBy = "division", fetch = FetchType.EAGER)
    private Set<Associate> associateList;

    @Override
    public String toString() {
        return "Division [id=" + id + ", name=" + name + "]";
    }
}
