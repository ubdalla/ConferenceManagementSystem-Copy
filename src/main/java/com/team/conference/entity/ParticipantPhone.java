package com.team.conference.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "participant_phone")
public class ParticipantPhone {
    @EmbeddedId
    private ParticipantPhoneId id;

    @MapsId("participantId")
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "participant_id", nullable = false)
    private Participant participant;

    public ParticipantPhone() {}

    public ParticipantPhone(Participant participant, String phone) {
        this.participant = participant;
        // participant_id is supplied by @MapsId when the parent is persisted.
        this.id = new ParticipantPhoneId(null, phone);
    }

    public ParticipantPhoneId getId() { return id; }
    public Participant getParticipant() { return participant; }
    public String getPhone() { return id == null ? null : id.getPhone(); }
}
