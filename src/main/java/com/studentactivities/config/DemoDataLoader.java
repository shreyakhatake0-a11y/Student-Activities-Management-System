package com.studentactivities.config;

import com.studentactivities.model.*;
import com.studentactivities.repository.*;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Configuration
public class DemoDataLoader {
    @Bean
    CommandLineRunner loadDemoData(StudentRepository students, ActivityRepository activities,
                                   RegistrationRepository registrations, AnnouncementRepository announcements) {
        return args -> {
            if (students.count() > 0 || activities.count() > 0 || announcements.count() > 0) return;

            Student s1 = students.save(new Student("Aarav Patil", "CS2401", "aarav@example.com", "4th", "Computer Engineering", true));
            Student s2 = students.save(new Student("Diya Shah", "CS2302", "diya@example.com", "3rd", "Computer Engineering", true));
            Student s3 = students.save(new Student("Ishaan More", "CS2203", "ishaan@example.com", "2nd", "Information Technology", true));
            Student s4 = students.save(new Student("Mira Joshi", "CS2104", "mira@example.com", "1st", "Computer Engineering", false));

            Activity a1 = activities.save(new Activity("Spring Boot Workshop", "Technical", LocalDate.now().plusDays(7), "Computer Lab 1", ActivityStatus.UPCOMING, 100));
            Activity a2 = activities.save(new Activity("Annual Sports Day", "Sports", LocalDate.now().plusDays(14), "College Ground", ActivityStatus.UPCOMING, 250));
            Activity a3 = activities.save(new Activity("Web Development Seminar", "Seminar", LocalDate.now().plusDays(2), "Seminar Hall", ActivityStatus.ONGOING, 120));
            Activity a4 = activities.save(new Activity("Cultural Fest", "Cultural", LocalDate.now().plusDays(30), "Main Auditorium", ActivityStatus.CANCELLED, 300));

            registrations.save(new Registration(s1, a1, LocalDateTime.now().minusHours(3), "REGISTERED"));
            registrations.save(new Registration(s2, a1, LocalDateTime.now().minusHours(2), "REGISTERED"));
            registrations.save(new Registration(s3, a2, LocalDateTime.now().minusHours(1), "REGISTERED"));
            registrations.save(new Registration(s1, a3, LocalDateTime.now().minusDays(1), "ATTENDED"));

            announcements.save(new Announcement("Welcome to Student Activities", "Check the dashboard regularly for upcoming activities and registration deadlines.", true, LocalDateTime.now().minusHours(5)));
            announcements.save(new Announcement("Spring Boot Workshop Registration", "Registration is open for the Spring Boot workshop.", true, LocalDateTime.now().minusHours(2)));
        };
    }
}
