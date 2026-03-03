package com.waterbody.complaintsystem.entity;

import java.time.LocalDate;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Complaint {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;
    private String description;
    private String photoUrl;

    private Double latitude;
    private Double longitude;

    private String status; // PENDING / IN_PROGRESS / RESOLVED / ESCALATED

    private LocalDate createdDate;
    private LocalDate deadlineDate;

    @ManyToOne
    private User citizen;

    @ManyToOne
    private Authority assignedAuthority;
}