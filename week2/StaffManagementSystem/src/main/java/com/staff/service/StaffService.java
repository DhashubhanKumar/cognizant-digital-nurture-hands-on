package com.staff.service;

import com.staff.model.StaffMember;
import com.staff.projection.StaffNameView;
import com.staff.projection.StaffSummaryDTO;
import com.staff.repository.StaffMemberRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.NoSuchElementException;

@Service
public class StaffService {

    @Autowired
    private StaffMemberRepository staffMemberRepository;

    public StaffMember getMemberById(Long id) {
        return staffMemberRepository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Staff member not found with id: " + id));
    }

    public StaffMember saveMember(StaffMember member) {
        return staffMemberRepository.save(member);
    }

    public List<StaffMember> getAllMembers() {
        return staffMemberRepository.findAll();
    }

    public void deleteMember(Long id) {
        staffMemberRepository.deleteById(id);
    }

    public Page<StaffMember> getMembersPaginated(int page, int size, String sortBy) {
        return staffMemberRepository.findAll(PageRequest.of(page, size, Sort.by(sortBy)));
    }

    public List<StaffMember> searchByName(String keyword) {
        return staffMemberRepository.findByFullNameContaining(keyword);
    }

    public List<StaffNameView> getStaffNamesOnly() {
        return staffMemberRepository.findAllProjectedBy();
    }

    public List<StaffSummaryDTO> getStaffSummaries() {
        return staffMemberRepository.findStaffSummaries();
    }
}
