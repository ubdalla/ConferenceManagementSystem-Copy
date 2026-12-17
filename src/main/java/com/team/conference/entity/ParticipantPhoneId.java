package com.team.conference.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import java.io.Serializable;
import java.util.Objects;

@Embeddable
public class ParticipantPhoneId implements Serializable {
    @Column(name = "participant_id")
    private Integer participantId;

    @Column(name = "phone", length = 20)
    private String phone;

    public ParticipantPhoneId() {}
    public ParticipantPhoneId(Integer participantId, String phone) {
        this.participantId = participantId;
        this.phone = phone;
    }

    public Integer getParticipantId() { return participantId; }
    public String getPhone() { return phone; }

    @Override
    public boolean equals(Object object) {
        if (this == object) return true;
        if (!(object instanceof ParticipantPhoneId that)) return false;
        return Objects.equals(participantId, that.participantId)
                && Objects.equals(phone, that.phone);
    }

    @Override
    public int hashCode() { return Objects.hash(participantId, phone); }
}
