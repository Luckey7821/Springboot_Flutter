package com.spring.model;



import javax.persistence.*;
import java.time.LocalDateTime;

@Entity
public class JobAlert {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String message;
    private String type; // POSTED, DEADLINE, ACCEPTED, REJECTED
    private LocalDateTime timestamp;
    private boolean active;

    // Constructors
    public JobAlert() {}

    public JobAlert(String message, String type, LocalDateTime timestamp, boolean active) {
        this.message = message;
        this.type = type;
        this.timestamp = timestamp;
        this.active = active;
    }

    // Getters and setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }

    public String getType() { return type; }
    public void setType(String type) { this.type = type; }

    public LocalDateTime getTimestamp() { return timestamp; }
    public void setTimestamp(LocalDateTime timestamp) { this.timestamp = timestamp; }

    public boolean isActive() { return active; }
    public void setActive(boolean active) { this.active = active; }
}
