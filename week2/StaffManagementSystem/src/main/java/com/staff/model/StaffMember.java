package com.staff.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Entity
@Table(name = "staff_members")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class StaffMember extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long staffId;

    @Column(nullable = false)
    private String fullName;

    @Column(unique = true)
    private String emailAddress;

    private String designation;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "team_id")
    private Team team;

    @Override
    public String toString() {
        return "StaffMember [staffId=" + staffId + ", fullName=" + fullName +
                ", emailAddress=" + emailAddress + ", designation=" + designation + "]";
    }
}
