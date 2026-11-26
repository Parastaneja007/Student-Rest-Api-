package com.codewithparas.LearningRESTApis.repository;

import com.codewithparas.LearningRESTApis.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface StudentRepository extends JpaRepository<Student, Long> {
}
