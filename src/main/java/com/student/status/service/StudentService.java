package com.student.status.service;

import com.student.status.entity.Student;
import com.student.status.entity.StudentStatusEnum;
import com.student.status.repository.StudentRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class StudentService {

    private final StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    public Page<Student> list(String keyword, String status, int page, int size) {
        String keywordPattern = (keyword == null || keyword.isEmpty()) ? null : "%" + keyword.trim() + "%";
        Pageable pageable = PageRequest.of(page, size, Sort.by("id").descending());
        return studentRepository.findByKeywordAndStatus(keywordPattern, status, pageable);
    }

    public Student getById(Long id) {
        return studentRepository.findById(id).orElse(null);
    }

    @Transactional
    public Student create(Student student) {
        normalizeStatus(student);
        if (studentRepository.existsByStudentNo(student.getStudentNo())) {
            throw new IllegalArgumentException("学号已存在：" + student.getStudentNo());
        }
        return studentRepository.save(student);
    }

    @Transactional
    public Student update(Long id, Student input) {
        Student existing = studentRepository.findById(id).orElse(null);
        if (existing == null) return null;
        normalizeStatus(input);
        if (input.getStudentNo() != null && !input.getStudentNo().equals(existing.getStudentNo())
                && studentRepository.existsByStudentNoAndIdNot(input.getStudentNo(), id)) {
            throw new IllegalArgumentException("学号已存在：" + input.getStudentNo());
        }
        if (input.getStudentNo() != null) existing.setStudentNo(input.getStudentNo());
        if (input.getName() != null) existing.setName(input.getName());
        if (input.getGender() != null) existing.setGender(input.getGender());
        if (input.getBirthDate() != null) existing.setBirthDate(input.getBirthDate());
        if (input.getClassName() != null) existing.setClassName(input.getClassName());
        if (input.getMajor() != null) existing.setMajor(input.getMajor());
        if (input.getEnrollDate() != null) existing.setEnrollDate(input.getEnrollDate());
        if (input.getStatus() != null) existing.setStatus(input.getStatus());
        return studentRepository.save(existing);
    }

    @Transactional
    public boolean delete(Long id) {
        if (!studentRepository.existsById(id)) return false;
        studentRepository.deleteById(id);
        return true;
    }

    public List<String> getStatusOptions() {
        return Arrays.stream(StudentStatusEnum.values())
                .map(StudentStatusEnum::getLabel)
                .collect(Collectors.toList());
    }

    private void normalizeStatus(Student student) {
        if (student.getStatus() == null || student.getStatus().isEmpty()) {
            student.setStatus(StudentStatusEnum.ENROLLED.getLabel());
            return;
        }
        StudentStatusEnum e = StudentStatusEnum.fromLabel(student.getStatus());
        if (e != null) {
            student.setStatus(e.getLabel());
        } else {
            student.setStatus(StudentStatusEnum.ENROLLED.getLabel());
        }
    }
}
