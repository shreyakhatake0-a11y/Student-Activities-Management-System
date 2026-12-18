package com.studentactivities.dto;

import java.util.List;
import java.util.Map;

public record DashboardSummary(
        long totalStudents,
        long activeStudents,
        long inactiveStudents,
        long totalActivities,
        long upcomingActivities,
        long ongoingActivities,
        long completedActivities,
        long cancelledActivities,
        long totalRegistrations,
        long activeRegistrations,
        Map<String, Long> activeStudentsByYear,
        Map<String, Long> registrationsByYear,
        List<ActivitySummary> popularActivities,
        List<ActivitySummary> upcomingActivityList,
        List<RegistrationSummary> recentRegistrations,
        List<AnnouncementSummary> latestAnnouncements,
        Map<String, String> quickLinks
) {
    public record ActivitySummary(Long id, String title, String category, String activityDate,
                                  String status, String venue, long participantCount) {}
    public record RegistrationSummary(Long id, String studentName, String rollNumber,
                                      String activityTitle, String registeredAt, String status) {}
    public record AnnouncementSummary(Long id, String title, String message, String createdAt) {}
}
