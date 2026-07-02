package com.learning.orm.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Entity
@Table(name = "nations")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Nation {

    @Id
    @Column(name = "nat_code")
    private String code;

    @Column(name = "nat_name")
    private String name;

    @Override
    public String toString() {
        return "Nation [code=" + code + ", name=" + name + "]";
    }
}
