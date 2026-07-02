package com.learning.orm.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import java.util.Date;
import java.util.Set;

@Entity
@Table(name = "associates")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Associate {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "assoc_id")
    private int id;

    @Column(name = "assoc_name")
    private String name;

    @Column(name = "assoc_salary")
    private double salary;

    @Column(name = "assoc_permanent")
    private boolean permanent;

    @Column(name = "assoc_dob")
    private Date dateOfBirth;

    @ManyToOne
    @JoinColumn(name = "assoc_div_id")
    private Division division;

    @ManyToMany(fetch = FetchType.EAGER)
    @JoinTable(name = "associate_competency",
            joinColumns = @JoinColumn(name = "ac_assoc_id"),
            inverseJoinColumns = @JoinColumn(name = "ac_comp_id"))
    private Set<Competency> competencyList;

    @Override
    public String toString() {
        return "Associate [id=" + id + ", name=" + name + ", salary=" + salary +
                ", permanent=" + permanent + ", dateOfBirth=" + dateOfBirth + "]";
    }
}
