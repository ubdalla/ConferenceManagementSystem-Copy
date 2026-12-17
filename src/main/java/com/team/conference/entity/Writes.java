package com.team.conference.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "writes", uniqueConstraints = {
        @UniqueConstraint(name = "uk_writes_paper_author_order", columnNames = {"paper_id", "author_order"})
})
public class Writes {
    @EmbeddedId
    private WritesId id;

    @MapsId("participantId")
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "participant_id", nullable = false)
    private Participant participant;

    @MapsId("paperId")
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "paper_id", nullable = false)
    private Paper paper;

    @Column(name = "author_order", nullable = false)
    private int authorOrder;

    public Writes() {}

    public Writes(Participant participant, Paper paper, int authorOrder) {
        if (authorOrder <= 0) throw new IllegalArgumentException("Author order must be greater than zero");
        this.participant = participant;
        this.paper = paper;
        // Both FK values are populated by @MapsId during persistence.
        this.id = new WritesId(null, null);
        this.authorOrder = authorOrder;
    }

    public WritesId getId() { return id; }
    public Participant getParticipant() { return participant; }
    public Paper getPaper() { return paper; }
    public int getAuthorOrder() { return authorOrder; }
    public void setAuthorOrder(int authorOrder) {
        if (authorOrder <= 0) throw new IllegalArgumentException("Author order must be greater than zero");
        this.authorOrder = authorOrder;
    }
}
