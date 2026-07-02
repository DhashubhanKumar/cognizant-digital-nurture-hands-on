package com.staff.repository;

import com.staff.model.StaffMember;
import com.staff.projection.StaffNameView;
import com.staff.projection.StaffSummaryDTO;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface StaffMemberRepository extends JpaRepository<StaffMember, Long> {

    List<StaffMember> findByFullNameContaining(String keyword);

    List<StaffMember> findByTeamTeamName(String teamName);

    @Query("SELECT s FROM StaffMember s WHERE s.team.teamId = :teamId")
    List<StaffMember> findMembersByTeamId(@Param("teamId") Long teamId);

    Page<StaffMember> findByTeamTeamId(Long teamId, Pageable pageable);

    List<StaffNameView> findAllProjectedBy();

    @Query("SELECT new com.staff.projection.StaffSummaryDTO(s.fullName, t.teamName, s.designation) " +
           "FROM StaffMember s JOIN s.team t")
    List<StaffSummaryDTO> findStaffSummaries();
}
