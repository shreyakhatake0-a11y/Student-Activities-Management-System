package com.studentactivities.repository;

import com.studentactivities.model.Registration;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import java.util.List;

public interface RegistrationRepository extends JpaRepository<Registration, Long> {
    long countByStatusIgnoreCase(String status);
    long countByActivityIdAndStatusIgnoreCase(Long activityId, String status);
    List<Registration> findTop5ByOrderByRegisteredAtDesc();
    @Query("select r.activity.id, r.activity.title, count(r) from Registration r where upper(r.status) = 'REGISTERED' group by r.activity.id, r.activity.title order by count(r) desc")
    List<Object[]> findPopularActivities();
    @Query("select r.student.academicYear, count(r) from Registration r where upper(r.status) = 'REGISTERED' group by r.student.academicYear")
    List<Object[]> countRegistrationsByStudentYear();
}
