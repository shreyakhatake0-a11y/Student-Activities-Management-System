package com.studentactivities.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import java.time.LocalDateTime;

@Entity
@Table(name = "announcements")
public class Announcement {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Announcement title is required")
    @Size(max = 120, message = "Announcement title must be at most 120 characters")
    @Column(nullable = false, length = 120)
    private String title;

    @NotBlank(message = "Announcement message is required")
    @Size(max = 1000, message = "Announcement message must be at most 1000 characters")
    @Column(nullable = false, length = 1000)
    private String message;

    @Column(nullable = false)
    private boolean published = true;

    @Column(nullable = false)
    private LocalDateTime createdAt = LocalDateTime.now();

    public Announcement() {}
    public Announcement(String title, String message, boolean published, LocalDateTime createdAt) {
        this.title = title; this.message = message; this.published = published; this.createdAt = createdAt;
    }
    public Long getId() { return id; }
    public String getTitle() { return title; }
    public String getMessage() { return message; }
    public boolean isPublished() { return published; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setId(Long id) { this.id = id; }
    public void setTitle(String title) { this.title = title; }
    public void setMessage(String message) { this.message = message; }
    public void setPublished(boolean published) { this.published = published; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
}
