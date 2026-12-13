package com.uni.user.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Table(name = "users")
@Getter @Setter
public class User {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false, columnDefinition = "bigint default 0")
    private long sessionVersion;

    @Column(unique = true)
    private String studentCode;          // null for admins

    @Column(nullable = false)
    private String name;

    @Column(nullable = false, unique = true)
    private String email;

    @Column(nullable = false)
    private String passwordHash;         // BCrypt

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Role role;

    @Enumerated(EnumType.STRING)
    private StudySystem studySystem;     // students only

    private Integer admissionYear;       // the batch (دفعة)
    private Long majorId;                // logical id in course-service; no cross-DB foreign key

    private String phone;
    private String address;

    @Column(nullable = false)
    private boolean active = true;

    // Academic standing: updated by grade-service after a term is published
    @Column(nullable = false)
    private int level = 1;
    @Column(nullable = false)
    private double gpa = 0.0;
    @Column(nullable = false)
    private int earnedHours = 0;
    @Column(nullable = false)
    private boolean academicWarning = false;

    @Column(nullable = false)
    private LocalDateTime createdAt = LocalDateTime.now();
}
