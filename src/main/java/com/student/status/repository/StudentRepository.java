package com.student.status.repository;

import com.student.status.entity.Student;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;

public interface StudentRepository extends JpaRepository<Student, Long> {

    Optional<Student> findByStudentNo(String studentNo);

    boolean existsByStudentNo(String studentNo);

    boolean existsByStudentNoAndIdNot(String studentNo, Long id);

    @Query("SELECT s FROM Student s WHERE " +
           "(:keywordPattern IS NULL OR s.studentNo LIKE :keywordPattern OR s.name LIKE :keywordPattern) " +
           "AND (:status IS NULL OR :status = '' OR s.status = :status)")
    Page<Student> findByKeywordAndStatus(
            @Param("keywordPattern") String keywordPattern,
            @Param("status") String status,
            Pageable pageable);
}
