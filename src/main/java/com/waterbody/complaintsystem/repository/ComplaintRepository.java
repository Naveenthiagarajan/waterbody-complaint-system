package com.waterbody.complaintsystem.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.waterbody.complaintsystem.entity.Complaint;

public interface ComplaintRepository extends JpaRepository<Complaint, Long> {
    
}