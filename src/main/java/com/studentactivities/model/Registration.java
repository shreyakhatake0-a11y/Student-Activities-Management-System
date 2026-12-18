package com.studentactivities.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDateTime;

@Entity
@Table(name = "registrations", uniqueConstraints = @UniqueConstraint(
        name = "uk_student_activity_registration", columnNames = {"student_id", "activity_id"}))
public class Registration {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull(message = "Student is required")
    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    @JoinColumn(name = "student_id", nullable = false)
    private Student student;

    @NotNull(message = "Activity is required")
    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    @JoinColumn(name = "activity_id", nullable = false)
    private Activity activity;

    @Column(nullable = false)
    private LocalDateTime registeredAt = LocalDateTime.now();

    @Column(nullable = false, length = 20)
    private String status = "REGISTERED";

    public Registration() {}
    public Registration(Student student, Activity activity, LocalDateTime registeredAt, String status) {
        this.student = student; this.activity = activity; this.registeredAt = registeredAt; this.status = status;
    }
    public Long getId() { return id; }
    public Student getStudent() { return student; }
    public Activity getActivity() { return activity; }
    public LocalDateTime getRegisteredAt() { return registeredAt; }
    public String getStatus() { return status; }
    public void setId(Long id) { this.id = id; }
    public void setStudent(Student student) { this.student = student; }
    public void setActivity(Activity activity) { this.activity = activity; }
    public void setRegisteredAt(LocalDateTime registeredAt) { this.registeredAt = registeredAt; }
    public void setStatus(String status) { this.status = status; }
}
