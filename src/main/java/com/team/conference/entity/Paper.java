package com.team.conference.entity;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "paper")
public class Paper {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "paper_id")
    private Integer paperId;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "conference_id", nullable = false)
    private Conference conference;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "session_id")
    private Session session;

    @Column(name = "title", nullable = false, length = 200)
    private String title;

    @Column(name = "abstract")
    private String abstractText;

    @Column(name = "submission_date", nullable = false)
    private LocalDate submissionDate;

    @Convert(converter = PaperStatusConverter.class)
    @Column(name = "status", nullable = false, length = 20)
    private PaperStatus status;

    @OneToMany(mappedBy = "paper", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Writes> authors = new ArrayList<>();

    public Paper() {}

    public Paper(Conference conference, Session session, String title, String abstractText,
                 LocalDate submissionDate, PaperStatus status) {
        this.conference = conference;
        this.session = session;
        this.title = title;
        this.abstractText = abstractText;
        this.submissionDate = submissionDate;
        this.status = status;
    }

    public void addAuthor(Participant participant, int authorOrder) {
        Writes write = new Writes(participant, this, authorOrder);
        authors.add(write);
        participant.getWrittenPapers().add(write);
    }

    public Integer getPaperId() { return paperId; }
    public Conference getConference() { return conference; }
    public void setConference(Conference conference) { this.conference = conference; }
    public Session getSession() { return session; }
    public void setSession(Session session) { this.session = session; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getAbstractText() { return abstractText; }
    public void setAbstractText(String abstractText) { this.abstractText = abstractText; }
    public LocalDate getSubmissionDate() { return submissionDate; }
    public void setSubmissionDate(LocalDate submissionDate) { this.submissionDate = submissionDate; }
    public PaperStatus getStatus() { return status; }
    public void setStatus(PaperStatus status) { this.status = status; }
    public List<Writes> getAuthors() { return authors; }
}
