package com.team.conference.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import java.io.Serializable;
import java.util.Objects;

@Embeddable
public class WritesId implements Serializable {
    @Column(name = "participant_id")
    private Integer participantId;

    @Column(name = "paper_id")
    private Integer paperId;

    public WritesId() {}
    public WritesId(Integer participantId, Integer paperId) {
        this.participantId = participantId;
        this.paperId = paperId;
    }

    public Integer getParticipantId() { return participantId; }
    public Integer getPaperId() { return paperId; }

    @Override
    public boolean equals(Object object) {
        if (this == object) return true;
        if (!(object instanceof WritesId that)) return false;
        return Objects.equals(participantId, that.participantId)
                && Objects.equals(paperId, that.paperId);
    }

    @Override
    public int hashCode() { return Objects.hash(participantId, paperId); }
}
