package com.studentactivities;

import com.studentactivities.model.*;
import jakarta.validation.Validator;
import jakarta.validation.ConstraintViolation;
import com.studentactivities.repository.*;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Set;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertFalse;

import static org.hamcrest.Matchers.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
class DashboardApiTests {
    @Autowired MockMvc mvc;
    @Autowired StudentRepository students;
    @Autowired ActivityRepository activities;
    @Autowired RegistrationRepository registrations;
    @Autowired AnnouncementRepository announcements;
    @Autowired Validator validator;

    @Test
    void healthEndpointReturnsSuccess() throws Exception {
        mvc.perform(get("/api/dashboard/health"))
                .andExpect(status().isOk())
                .andExpect(content().string("Dashboard API is running"));
    }

    @Test
    void dashboardReturnsAllRequiredSections() throws Exception {
        mvc.perform(get("/api/dashboard").accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.totalStudents", isA(Number.class)))
                .andExpect(jsonPath("$.activeStudents", isA(Number.class)))
                .andExpect(jsonPath("$.totalActivities", isA(Number.class)))
                .andExpect(jsonPath("$.upcomingActivities", isA(Number.class)))
                .andExpect(jsonPath("$.totalRegistrations", isA(Number.class)))
                .andExpect(jsonPath("$['activeStudentsByYear']['1st']", isA(Number.class)))
                .andExpect(jsonPath("$['registrationsByYear']['4th']", isA(Number.class)))
                .andExpect(jsonPath("$.popularActivities", isA(java.util.List.class)))
                .andExpect(jsonPath("$.upcomingActivityList", isA(java.util.List.class)))
                .andExpect(jsonPath("$.recentRegistrations", isA(java.util.List.class)))
                .andExpect(jsonPath("$.latestAnnouncements", isA(java.util.List.class)))
                .andExpect(jsonPath("$.quickLinks.students", is("/api/students")));
    }

    @Test
    void dashboardShowsCurrentDatabaseCounts() throws Exception {
        long before = students.count();
        students.save(new Student("Test Student", "TST-" + System.nanoTime(),
                "test" + System.nanoTime() + "@example.com", "4th", "Computer Engineering", true));
        mvc.perform(get("/api/dashboard"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.totalStudents", is((int) before + 1)));
    }

    @Test
    void dashboardResponseUsesJsonContentType() throws Exception {
        mvc.perform(get("/api/dashboard"))
                .andExpect(status().isOk())
                .andExpect(content().contentTypeCompatibleWith(MediaType.APPLICATION_JSON));
    }

    @Test
    void studentValidationRejectsMissingAndInvalidFields() {
        Student invalid = new Student("", "", "not-an-email", "fifth", "", true);
        Set<ConstraintViolation<Student>> violations = validator.validate(invalid);
        assertTrue(violations.size() >= 4, "Expected validation errors for required fields, email and year");
    }

    @Test
    void studentValidationAcceptsValidStudent() {
        Student valid = new Student("Test Student", "VAL-100", "valid@example.com", "4th", "Computer Engineering", true);
        assertTrue(validator.validate(valid).isEmpty());
    }

    @Test
    void activityValidationRejectsPastDateAndZeroCapacity() {
        Activity invalid = new Activity("", "Technical", LocalDate.now().minusDays(1), "", ActivityStatus.UPCOMING, 0);
        Set<ConstraintViolation<Activity>> violations = validator.validate(invalid);
        assertTrue(violations.size() >= 4, "Expected validation errors for title, past date, venue and capacity");
    }

    @Test
    void activityValidationAcceptsValidActivity() {
        Activity valid = new Activity("Test Workshop", "Technical", LocalDate.now().plusDays(3), "Lab 2", ActivityStatus.UPCOMING, 25);
        assertFalse(validator.validate(valid).stream().findAny().isPresent());
    }

    @Test
    void demoDataHasExpectedValidationFriendlyRecords() throws Exception {
        mvc.perform(get("/api/dashboard"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.totalStudents", greaterThanOrEqualTo(0)))
                .andExpect(jsonPath("$.activeStudentsByYear", notNullValue()));
    }
}
