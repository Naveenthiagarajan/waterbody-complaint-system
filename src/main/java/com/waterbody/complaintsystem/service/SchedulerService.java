package com.waterbody.complaintsystem.service;

import java.time.LocalDate;
import java.util.List;

import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import com.waterbody.complaintsystem.entity.Complaint;
import com.waterbody.complaintsystem.repository.ComplaintRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class SchedulerService {

    private final ComplaintRepository complaintRepository;

    @Scheduled(cron = "0 0 0 * * ?") // Every day at midnight
    public void checkDeadlines() {

        List<Complaint> complaints = complaintRepository.findAll();

        for (Complaint complaint : complaints) {

            if (!complaint.getStatus().equals("RESOLVED") &&
                complaint.getDeadlineDate().isBefore(LocalDate.now())) {

                complaint.setStatus("ESCALATED");
                complaintRepository.save(complaint);
            }
        }
    }
}