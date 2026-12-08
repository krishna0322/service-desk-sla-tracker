
package com.devlabs.servicedesk.dto;

import com.devlabs.servicedesk.entity.Ticket;

import java.time.LocalDateTime;

public class TicketSummary {

    private Long id;

    private String title;

    private String priority;

    private String status;

    private Long assigneeId;

    private LocalDateTime dueAt;

    public TicketSummary(Ticket ticket) {

        this.id = ticket.getId();

        this.title = ticket.getTitle();

        this.priority = ticket.getPriority().name();

        this.status = ticket.getStatus().name();

        // These fields will be populated when

        // we expand the Ticket entity later.

        this.assigneeId = null;

        this.dueAt = null;

    }

    public Long getId() {

        return id;

    }

    public String getTitle() {

        return title;

    }

    public String getPriority() {

        return priority;

    }

    public String getStatus() {

        return status;

    }

    public Long getAssigneeId() {

        return assigneeId;

    }

    public LocalDateTime getDueAt() {

        return dueAt;

    }

}

 