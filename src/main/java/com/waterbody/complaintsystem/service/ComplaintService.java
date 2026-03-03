package com.waterbody.complaintsystem.service;

import java.time.LocalDate;
import java.util.List;

import org.springframework.stereotype.Service;

import com.waterbody.complaintsystem.entity.Authority;
import com.waterbody.complaintsystem.entity.Complaint;
import com.waterbody.complaintsystem.repository.AuthorityRepository;
import com.waterbody.complaintsystem.repository.ComplaintRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ComplaintService {

    private final ComplaintRepository complaintRepository;
    private final AuthorityRepository authorityRepository;

    public Complaint createComplaint(Complaint complaint) {

        complaint.setStatus("PENDING");
        complaint.setCreatedDate(LocalDate.now());
        complaint.setDeadlineDate(LocalDate.now().plusDays(7));

        // Simple auto-assignment (first authority for now)
        List<Authority> authorities = authorityRepository.findAll();

    if (authorities.isEmpty()) {
        throw new RuntimeException("No authority available to assign complaint");
    }

    Authority authority = authorities.get(0);
        complaint.setAssignedAuthority(authority);

        return complaintRepository.save(complaint);
    }

    public Complaint updateStatus(Long id, String status) {
        Complaint complaint = complaintRepository.findById(id)
                .orElseThrow();

        complaint.setStatus(status);
        return complaintRepository.save(complaint);
    }

    public List<Complaint> getAllComplaints() {
    return complaintRepository.findAll();
    }

    
}
