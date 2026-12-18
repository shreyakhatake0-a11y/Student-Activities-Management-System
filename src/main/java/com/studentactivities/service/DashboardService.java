package com.studentactivities.service;

import com.studentactivities.dto.DashboardSummary;
import com.studentactivities.model.*;
import com.studentactivities.repository.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.*;

@Service
public class DashboardService {
    private final StudentRepository students;
    private final ActivityRepository activities;
    private final RegistrationRepository registrations;
    private final AnnouncementRepository announcements;

    public DashboardService(StudentRepository students, ActivityRepository activities,
                            RegistrationRepository registrations, AnnouncementRepository announcements) {
        this.students = students;
        this.activities = activities;
        this.registrations = registrations;
        this.announcements = announcements;
    }

    @Transactional(readOnly = true)
    public DashboardSummary getSummary() {
        Map<String, Long> studentYearCounts = new LinkedHashMap<>();
        for (String year : List.of("1st", "2nd", "3rd", "4th")) studentYearCounts.put(year, 0L);
        for (Object[] row : students.countActiveStudentsByYear()) {
            studentYearCounts.put(String.valueOf(row[0]), ((Number) row[1]).longValue());
        }

        Map<String, Long> registrationYearCounts = new LinkedHashMap<>();
        for (String year : List.of("1st", "2nd", "3rd", "4th")) registrationYearCounts.put(year, 0L);
        for (Object[] row : registrations.countRegistrationsByStudentYear()) {
            registrationYearCounts.put(String.valueOf(row[0]), ((Number) row[1]).longValue());
        }

        List<DashboardSummary.ActivitySummary> popular = registrations.findPopularActivities().stream()
                .limit(5)
                .map(row -> {
                    Long id = ((Number) row[0]).longValue();
                    String title = String.valueOf(row[1]);
                    long count = ((Number) row[2]).longValue();
                    Activity activity = activities.findById(id).orElse(null);
                    return new DashboardSummary.ActivitySummary(id, title,
                            activity == null ? "Unknown" : activity.getCategory(),
                            activity == null ? "" : activity.getActivityDate().toString(),
                            activity == null ? "UNKNOWN" : activity.getStatus().name(),
                            activity == null ? "" : activity.getVenue(), count);
                }).toList();

        List<DashboardSummary.ActivitySummary> upcoming = activities
                .findTop5ByStatusAndActivityDateGreaterThanEqualOrderByActivityDateAsc(ActivityStatus.UPCOMING, LocalDate.now())
                .stream().map(a -> new DashboardSummary.ActivitySummary(
                        a.getId(), a.getTitle(), a.getCategory(), a.getActivityDate().toString(),
                        a.getStatus().name(), a.getVenue(),
                        registrations.countByActivityIdAndStatusIgnoreCase(a.getId(), "REGISTERED")))
                .toList();

        List<DashboardSummary.RegistrationSummary> recent = registrations.findTop5ByOrderByRegisteredAtDesc()
                .stream().map(r -> new DashboardSummary.RegistrationSummary(
                        r.getId(), r.getStudent().getName(), r.getStudent().getRollNumber(),
                        r.getActivity().getTitle(), r.getRegisteredAt().toString(), r.getStatus()))
                .toList();

        List<DashboardSummary.AnnouncementSummary> latest = announcements.findTop5ByPublishedTrueOrderByCreatedAtDesc()
                .stream().map(a -> new DashboardSummary.AnnouncementSummary(
                        a.getId(), a.getTitle(), a.getMessage(), a.getCreatedAt().toString()))
                .toList();

        Map<String, String> quickLinks = new LinkedHashMap<>();
        quickLinks.put("students", "/api/students");
        quickLinks.put("activities", "/api/activities");
        quickLinks.put("registrations", "/api/registrations");
        quickLinks.put("reports", "/api/reports");
        quickLinks.put("announcements", "/api/announcements");

        return new DashboardSummary(
                students.count(), students.countByActiveTrue(), students.countByActiveFalse(),
                activities.count(), activities.countByStatus(ActivityStatus.UPCOMING),
                activities.countByStatus(ActivityStatus.ONGOING),
                activities.countByStatus(ActivityStatus.COMPLETED),
                activities.countByStatus(ActivityStatus.CANCELLED),
                registrations.count(), registrations.countByStatusIgnoreCase("REGISTERED"),
                studentYearCounts, registrationYearCounts, popular, upcoming, recent, latest, quickLinks
        );
    }
}
