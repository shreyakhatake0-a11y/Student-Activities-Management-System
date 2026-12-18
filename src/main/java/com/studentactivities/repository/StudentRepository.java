package com.studentactivities.repository;

import com.studentactivities.model.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.List;

public interface StudentRepository extends JpaRepository<Student, Long> {
    long countByActiveTrue();
    long countByActiveFalse();
    long countByAcademicYearAndActiveTrue(String academicYear);
    @Query("select s.academicYear, count(s) from Student s where s.active = true group by s.academicYear")
    List<Object[]> countActiveStudentsByYear();
}
