package com.examly.springapp.service;

import java.util.Arrays;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.examly.springapp.dto.CreateTicketRequest;
import com.examly.springapp.dto.UpdateTicketStatusRequest;
import com.examly.springapp.model.Ticket;
import com.examly.springapp.model.TicketCategory;
import com.examly.springapp.model.TicketPriority;
import com.examly.springapp.model.TicketStatus;
import com.examly.springapp.repository.TicketRepository;

import jakarta.persistence.EntityNotFoundException;

@Service
public class TicketService {
    @Autowired
    private TicketRepository ticketRepository;

    public Ticket createTicket(CreateTicketRequest req) {
        Ticket ticket = new Ticket();
        ticket.setTitle(req.getTitle());
        ticket.setDescription(req.getDescription());
        ticket.setPriority(TicketPriority.valueOf(req.getPriority()));
        ticket.setCategory(TicketCategory.valueOf(req.getCategory()));
        ticket.setReportedBy(req.getReportedBy());
        ticket.setStatus(TicketStatus.OPEN);
        ticket.setComment(req.getComment());
        return ticketRepository.save(ticket);
    }

    public List<Ticket> getAllTickets() {
        return ticketRepository.findAll();
    }

    public Ticket getTicketById(Long id) {
        return ticketRepository.findById(id)
            .orElseThrow(() -> new ResponseStatusException(
            HttpStatus.NOT_FOUND, "Ticket not found"));

    }

   private static final List<String> ALLOWED_STATUSES = Arrays.asList("OPEN", "IN_PROGRESS", "CLOSED");
   public void updateTicketStatus(Long id, String status, String comment) {
        if (!ALLOWED_STATUSES.contains(status)) {
        throw new ResponseStatusException(
        HttpStatus.BAD_REQUEST,"Status must be one of: " + ALLOWED_STATUSES);
        }
        Ticket ticket = ticketRepository.findById(id)
        .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Ticket not found"));
        ticket.setStatus(TicketStatus.valueOf(status));
        ticket.setComment(comment);
        ticketRepository.save(ticket);
    }
}
                            
