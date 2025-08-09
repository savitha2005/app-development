package com.examly.springapp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;


import org.springframework.web.bind.annotation.RestController;

import com.examly.springapp.dto.CreateTicketRequest;
import com.examly.springapp.dto.UpdateTicketStatusRequest;
import com.examly.springapp.model.Ticket;
import com.examly.springapp.service.TicketService;

import jakarta.annotation.PostConstruct;

@RestController
@RequestMapping("/api/tickets")
public class TicketController {
    @Autowired
    private TicketService ticketService;
    @PostMapping
    public ResponseEntity<Ticket> createTicket(@RequestBody CreateTicketRequest req){
        Ticket created=ticketService.createTicket(req);
        return new ResponseEntity<>(created,HttpStatus.CREATED);
              

    }
    @GetMapping
    public ResponseEntity<List<Ticket>> getAll(){
        return ResponseEntity.ok(ticketService.getAllTickets());
    }
    @GetMapping("/{id}")
    public ResponseEntity<Ticket> getById(@PathVariable Long id){
        return ResponseEntity.ok(ticketService.getTicketById(id));
    }
    @PatchMapping("/{id}/status")
    public ResponseEntity<Ticket> updateStatus(@PathVariable Long id,@RequestBody  UpdateTicketStatusRequest req){
        ticketService.updateTicketStatus(id, req.getStatus(), req.getComment());
        Ticket updatedtTicket=ticketService.getTicketById(id);
        return ResponseEntity.ok(updatedtTicket);
    }


    


}
