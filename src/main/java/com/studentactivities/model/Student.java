package com.studentactivities.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

@Entity
@Table(name = "students", uniqueConstraints = {
        @UniqueConstraint(name = "uk_student_roll_number", columnNames = "roll_number"),
        @UniqueConstraint(name = "uk_student_email", columnNames = "email")
})
public class Student {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Student name is required")
    @Size(max = 80, message = "Student name must be at most 80 characters")
    @Column(nullable = false, length = 80)
    private String name;

    @NotBlank(message = "Roll number is required")
    @Size(max = 30, message = "Roll number must be at most 30 characters")
    @Column(name = "roll_number", nullable = false, unique = true, length = 30)
    private String rollNumber;

    @NotBlank(message = "Email is required")
    @Email(message = "Enter a valid email address")
    @Size(max = 120, message = "Email must be at most 120 characters")
    @Column(nullable = false, unique = true, length = 120)
    private String email;

    @NotBlank(message = "Academic year is required")
    @Pattern(regexp = "1st|2nd|3rd|4th", message = "Academic year must be 1st, 2nd, 3rd, or 4th")
    @Column(name = "academic_year", nullable = false, length = 3)
    private String academicYear;

    @NotBlank(message = "Department is required")
    @Size(max = 80, message = "Department must be at most 80 characters")
    @Column(nullable = false, length = 80)
    private String department;

    @Column(nullable = false)
    private boolean active = true;

    public Student() {}
    public Student(String name, String rollNumber, String email, String academicYear, String department, boolean active) {
        this.name = name; this.rollNumber = rollNumber; this.email = email;
        this.academicYear = academicYear; this.department = department; this.active = active;
    }
    public Long getId() { return id; }
    public String getName() { return name; }
    public String getRollNumber() { return rollNumber; }
    public String getEmail() { return email; }
    public String getAcademicYear() { return academicYear; }
    public String getDepartment() { return department; }
    public boolean isActive() { return active; }
    public void setId(Long id) { this.id = id; }
    public void setName(String name) { this.name = name; }
    public void setRollNumber(String rollNumber) { this.rollNumber = rollNumber; }
    public void setEmail(String email) { this.email = email; }
    public void setAcademicYear(String academicYear) { this.academicYear = academicYear; }
    public void setDepartment(String department) { this.department = department; }
    public void setActive(boolean active) { this.active = active; }
}
