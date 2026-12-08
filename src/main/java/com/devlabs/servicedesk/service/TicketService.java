

package com.devlabs.servicedesk.service;

import com.devlabs.servicedesk.entity.Priority;

import com.devlabs.servicedesk.entity.Ticket;

import com.devlabs.servicedesk.entity.TicketStatus;

import com.devlabs.servicedesk.entity.UserAccount;

import com.devlabs.servicedesk.repository.TicketRepository;

import com.devlabs.servicedesk.repository.UserAccountRepository;

import com.devlabs.servicedesk.dto.TicketResponse;

import com.devlabs.servicedesk.dto.TicketSummary;

import com.devlabs.servicedesk.dto.TicketPageResponse;

import com.devlabs.servicedesk.exception.TicketNotFoundException;

import org.springframework.data.domain.Page;

import org.springframework.data.domain.PageRequest;

import org.springframework.data.domain.Pageable;

import org.springframework.data.domain.Sort;

import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

import java.util.List;

import java.util.Set;

@Service

public class TicketService {

    private final TicketRepository ticketRepository;

    private final UserAccountRepository userAccountRepository;

    public TicketService(

            TicketRepository ticketRepository,

            UserAccountRepository userAccountRepository) {

        this.ticketRepository = ticketRepository;

        this.userAccountRepository = userAccountRepository;

    }

    // Create ticket

    public TicketResponse createTicket(

            String title,

            String description,

            String priority) {

        // Find the demo employee who will be the requester

        UserAccount requester = userAccountRepository

                .findByUsername("maya")

                .orElseThrow(() ->

                        new IllegalStateException(

                                "Demo employee maya was not found"

                        )

                );

        Ticket ticket = new Ticket();

        ticket.setTitle(title);

        ticket.setDescription(description);

        ticket.setPriority(Priority.valueOf(priority));

        ticket.setStatus(TicketStatus.OPEN);

        // Assign the requester before saving

        ticket.setRequester(requester);

        ticket.setCreatedAt(LocalDateTime.now());

        Ticket savedTicket = ticketRepository.save(ticket);

        return new TicketResponse(savedTicket);

    }

    // Get ticket by ID

    public TicketResponse getTicketById(Long id) {

        Ticket ticket = ticketRepository.findById(id)

                .orElseThrow(() ->

                        new TicketNotFoundException(

                                "Ticket not found with ID: " + id

                        )

                );

        return new TicketResponse(ticket);

    }

    // Filter and paginate tickets

    public TicketPageResponse getTickets(

            String status,

            String priority,

            int page,

            int size) {

        validateStatus(status);

        validatePriority(priority);

        if (page < 0) {

            throw new IllegalArgumentException(

                    "Page number cannot be negative"

            );

        }

        if (size < 1 || size > 100) {

            throw new IllegalArgumentException(

                    "Page size must be between 1 and 100"

            );

        }

        Pageable pageable = PageRequest.of(

                page,

                size,

                Sort.by(

                        Sort.Order.desc("createdAt"),

                        Sort.Order.desc("id")

                )

        );

        Page<Ticket> ticketPage =

                ticketRepository.searchTickets(

                        status,

                        priority,

                        pageable

                );

        List<TicketSummary> items = ticketPage.getContent()

                .stream()

                .map(TicketSummary::new)

                .toList();

        return new TicketPageResponse(

                ticketPage.getNumber(),

                ticketPage.getSize(),

                ticketPage.getTotalElements(),

                items

        );

    }

    private void validateStatus(String status) {

        if (status != null &&

                !Set.of("OPEN", "IN_PROGRESS", "RESOLVED")

                        .contains(status)) {

            throw new IllegalArgumentException(

                    "Invalid status. Allowed values are OPEN, IN_PROGRESS, RESOLVED"

            );

        }

    }

    private void validatePriority(String priority) {

        if (priority != null &&

                !Set.of("LOW", "MEDIUM", "HIGH")

                        .contains(priority)) {

            throw new IllegalArgumentException(

                    "Invalid priority. Allowed values are LOW, MEDIUM, HIGH"

            );

        }

    }

}

 