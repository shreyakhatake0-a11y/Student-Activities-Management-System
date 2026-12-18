package com.studentactivities.repository;

import com.studentactivities.model.Activity;
import com.studentactivities.model.ActivityStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import java.time.LocalDate;
import java.util.List;

public interface ActivityRepository extends JpaRepository<Activity, Long> {
    long countByStatus(ActivityStatus status);
    List<Activity> findTop5ByStatusAndActivityDateGreaterThanEqualOrderByActivityDateAsc(ActivityStatus status, LocalDate date);
    List<Activity> findTop5ByOrderByActivityDateDesc();
}
