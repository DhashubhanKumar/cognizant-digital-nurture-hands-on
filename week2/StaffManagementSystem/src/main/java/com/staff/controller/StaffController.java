package com.staff.controller;

import com.staff.model.StaffMember;
import com.staff.projection.StaffNameView;
import com.staff.projection.StaffSummaryDTO;
import com.staff.service.StaffService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/staff")
public class StaffController {

    @Autowired
    private StaffService staffService;

    @GetMapping
    public List<StaffMember> getAll() {
        return staffService.getAllMembers();
    }

    @GetMapping("/{id}")
    public ResponseEntity<StaffMember> getById(@PathVariable Long id) {
        return ResponseEntity.ok(staffService.getMemberById(id));
    }

    @PostMapping
    public StaffMember create(@RequestBody StaffMember member) {
        return staffService.saveMember(member);
    }

    @PutMapping("/{id}")
    public ResponseEntity<StaffMember> update(@PathVariable Long id, @RequestBody StaffMember details) {
        StaffMember existing = staffService.getMemberById(id);
        existing.setFullName(details.getFullName());
        existing.setEmailAddress(details.getEmailAddress());
        existing.setDesignation(details.getDesignation());
        existing.setTeam(details.getTeam());
        return ResponseEntity.ok(staffService.saveMember(existing));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        staffService.deleteMember(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/paginated")
    public Page<StaffMember> getPaginated(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size,
            @RequestParam(defaultValue = "fullName") String sortBy) {
        return staffService.getMembersPaginated(page, size, sortBy);
    }

    @GetMapping("/search")
    public List<StaffMember> search(@RequestParam String keyword) {
        return staffService.searchByName(keyword);
    }

    @GetMapping("/names")
    public List<StaffNameView> getNames() {
        return staffService.getStaffNamesOnly();
    }

    @GetMapping("/summaries")
    public List<StaffSummaryDTO> getSummaries() {
        return staffService.getStaffSummaries();
    }
}
