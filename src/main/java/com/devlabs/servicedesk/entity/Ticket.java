

package com.devlabs.servicedesk.entity;

import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity

@Table(name = "tickets")

public class Ticket {

    @Id

    @GeneratedValue(strategy = GenerationType.IDENTITY)

    private Long id;

    @Column(nullable = false)

    private String title;

    @Column(nullable = false, length = 1000)

    private String description;

    @Enumerated(EnumType.STRING)

    @Column(nullable = false)

    private TicketStatus status = TicketStatus.OPEN;

    @Enumerated(EnumType.STRING)

    @Column(nullable = false)

    private Priority priority = Priority.MEDIUM;

    // Person who created the ticket

    @ManyToOne(fetch = FetchType.LAZY, optional = false)

    @JoinColumn(name = "requester_id", nullable = false)

    private UserAccount requester;

    // Agent assigned to the ticket (can be null initially)

    @ManyToOne(fetch = FetchType.LAZY)

    @JoinColumn(name = "assignee_id")

    private UserAccount assignee;

    private LocalDateTime createdAt = LocalDateTime.now();

    // Default constructor required by JPA

    public Ticket() {

    }

    // Getters and setters

    public Long getId() {

        return id;

    }

    public void setId(Long id) {

        this.id = id;

    }

    public String getTitle() {

        return title;

    }

    public void setTitle(String title) {

        this.title = title;

    }

    public String getDescription() {

        return description;

    }

    public void setDescription(String description) {

        this.description = description;

    }

    public TicketStatus getStatus() {

        return status;

    }

    public void setStatus(TicketStatus status) {

        this.status = status;

    }

    public Priority getPriority() {

        return priority;

    }

    public void setPriority(Priority priority) {

        this.priority = priority;

    }

    public UserAccount getRequester() {

        return requester;

    }

    public void setRequester(UserAccount requester) {

        this.requester = requester;

    }

    public UserAccount getAssignee() {

        return assignee;

    }

    public void setAssignee(UserAccount assignee) {

        this.assignee = assignee;

    }

    public LocalDateTime getCreatedAt() {

        return createdAt;

    }

    public void setCreatedAt(LocalDateTime createdAt) {

        this.createdAt = createdAt;

    }

}

 