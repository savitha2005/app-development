package com.examly.springapp.model;


import lombok.Getter;
import lombok.*;
import jakarta.persistence.*;

@Entity


public class Ticket {
public Long getId() {
        return Id;
    }
    public void setId(Long id) {
        Id = id;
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
    public TicketPriority getPriority() {
        return priority;
    }
    public void setPriority(TicketPriority priority) {
        this.priority = priority;
    }
    public TicketCategory getCategory() {
        return category;
    }
    public void setCategory(TicketCategory category) {
        this.category = category;
    }
    public String getReportedBy() {
        return reportedBy;
    }
    public Ticket() {
    }
    public void setReportedBy(String reportedBy) {
        this.reportedBy = reportedBy;
    }
    public TicketStatus getStatus() {
        return status;
    }
    public void setStatus(TicketStatus status) {
        this.status = status;
    }
    public String getComment() {
        return comment;
    }
    public void setComment(String comment) {
        this.comment = comment;
    }
@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
private Long Id;
private String title;
private String description;
@Enumerated(EnumType.STRING)
private TicketPriority priority;
@Enumerated(EnumType.STRING)
private TicketCategory category;
private String reportedBy;
@Enumerated(EnumType.STRING)
private  TicketStatus status;
@Column(length=1000)
private String comment;
public Ticket(Long id, String title, String description, TicketPriority priority, TicketCategory category,
        String reportedBy, TicketStatus status, String comment) {
    Id = id;
    this.title = title;
    this.description = description;
    this.priority = priority;
    this.category = category;
    this.reportedBy = reportedBy;
    this.status = status;
    this.comment = comment;
}
}
