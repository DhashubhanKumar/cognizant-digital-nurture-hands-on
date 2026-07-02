package com.staff;

import com.staff.model.Team;
import com.staff.model.StaffMember;
import com.staff.repository.TeamRepository;
import com.staff.repository.StaffMemberRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class StaffManagementApplicationTests {

    @Autowired
    private StaffMemberRepository staffMemberRepository;

    @Autowired
    private TeamRepository teamRepository;

    @Test
    void contextLoads() {
    }

    @Test
    void testCreateTeamAndMember() {
        Team team = new Team();
        team.setTeamName("QA");
        teamRepository.save(team);

        StaffMember member = new StaffMember();
        member.setFullName("John Miller");
        member.setEmailAddress("john.miller@company.com");
        member.setDesignation("Test Lead");
        member.setTeam(team);
        staffMemberRepository.save(member);

        assertNotNull(member.getStaffId());
        assertEquals("QA", member.getTeam().getTeamName());
    }
}
