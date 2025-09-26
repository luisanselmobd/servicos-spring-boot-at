package com.infnet.professor.repositories;

import com.infnet.professor.models.Grade;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface GradeRepository extends JpaRepository<Grade, Long> {
    List<Grade> findByDisciplineId(Long disciplineId);
    Optional<Grade> findByStudentIdAndDisciplineId(Long studentId, Long disciplineId);
}
