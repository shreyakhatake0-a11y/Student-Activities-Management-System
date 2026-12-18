package com.studentactivities.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "activities")
public class Activity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Activity title is required")
    @Size(max = 120, message = "Title must be at most 120 characters")
    @Column(nullable = false, length = 120)
    private String title;

    @NotBlank(message = "Category is required")
    @Size(max = 50, message = "Category must be at most 50 characters")
    @Column(nullable = false, length = 50)
    private String category;

    @NotNull(message = "Activity date is required")
    @FutureOrPresent(message = "Activity date cannot be in the past")
    @Column(name = "activity_date", nullable = false)
    private LocalDate activityDate;

    @NotBlank(message = "Venue is required")
    @Size(max = 120, message = "Venue must be at most 120 characters")
    @Column(nullable = false, length = 120)
    private String venue;

    @NotNull(message = "Activity status is required")
    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private ActivityStatus status = ActivityStatus.UPCOMING;

    @NotNull(message = "Maximum participants is required")
    @Min(value = 1, message = "Maximum participants must be at least 1")
    @Max(value = 10000, message = "Maximum participants cannot exceed 10000")
    @Column(name = "max_participants", nullable = false)
    private Integer maxParticipants = 100;

    public Activity() {}
    public Activity(String title, String category, LocalDate activityDate, String venue,
                    ActivityStatus status, Integer maxParticipants) {
        this.title = title; this.category = category; this.activityDate = activityDate;
        this.venue = venue; this.status = status; this.maxParticipants = maxParticipants;
    }
    public Long getId() { return id; }
    public String getTitle() { return title; }
    public String getCategory() { return category; }
    public LocalDate getActivityDate() { return activityDate; }
    public String getVenue() { return venue; }
    public ActivityStatus getStatus() { return status; }
    public Integer getMaxParticipants() { return maxParticipants; }
    public void setId(Long id) { this.id = id; }
    public void setTitle(String title) { this.title = title; }
    public void setCategory(String category) { this.category = category; }
    public void setActivityDate(LocalDate activityDate) { this.activityDate = activityDate; }
    public void setVenue(String venue) { this.venue = venue; }
    public void setStatus(ActivityStatus status) { this.status = status; }
    public void setMaxParticipants(Integer maxParticipants) { this.maxParticipants = maxParticipants; }
}
