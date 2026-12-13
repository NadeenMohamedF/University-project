package com.uni.user.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

/** Committed together with the assignments, so a retry cannot repeat an audit or undo a later edit. */
@Entity
@Table(name = "major_publications")
public class MajorPublication {
    @Id
    private Long roundId;

    protected MajorPublication() {}

    public MajorPublication(Long roundId) {
        this.roundId = roundId;
    }
}
