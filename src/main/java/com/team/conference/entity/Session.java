package com.team.conference.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "session")
public class Session {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "session_id")
    private Integer sessionId;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "conference_id", nullable = false)
    private Conference conference;

    @Column(name = "title", nullable = false, length = 150)
    private String title;

    @Column(name = "start_time", nullable = false)
    private LocalDateTime startTime;

    @Column(name = "end_time", nullable = false)
    private LocalDateTime endTime;

    @Column(name = "room_name", length = 60)
    private String roomName;

    @OneToMany(mappedBy = "session")
    private List<Paper> papers = new ArrayList<>();

    public Session() {}

    public Session(Conference conference, String title, LocalDateTime startTime,
                   LocalDateTime endTime, String roomName) {
        this.conference = conference;
        this.title = title;
        this.startTime = startTime;
        this.endTime = endTime;
        this.roomName = roomName;
    }

    public void addPaper(Paper paper) {
        papers.add(paper);
        paper.setSession(this);
    }

    public Integer getSessionId() { return sessionId; }
    public Conference getConference() { return conference; }
    public void setConference(Conference conference) { this.conference = conference; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public LocalDateTime getStartTime() { return startTime; }
    public void setStartTime(LocalDateTime startTime) { this.startTime = startTime; }
    public LocalDateTime getEndTime() { return endTime; }
    public void setEndTime(LocalDateTime endTime) { this.endTime = endTime; }
    public String getRoomName() { return roomName; }
    public void setRoomName(String roomName) { this.roomName = roomName; }
    public List<Paper> getPapers() { return papers; }
}
