package com.uni.user.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.util.UUID;

/** Stored in the same transaction as the standing updates. */
@Entity
@Table(name = "grade_standing_receipts")
public class GradeStandingReceipt {
    @Id
    private UUID id;
}
