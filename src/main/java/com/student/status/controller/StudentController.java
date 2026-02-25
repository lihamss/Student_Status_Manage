package com.student.status.controller;

import com.student.status.common.Result;
import com.student.status.entity.Student;
import com.student.status.service.StudentService;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/students")
public class StudentController {

    private final StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    @GetMapping
    public Result<Page<Student>> list(
            @RequestParam(required = false) String keyword,
            @RequestParam(required = false) String status,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        Page<Student> data = studentService.list(keyword, status, page, size);
        return Result.success(data);
    }

    @GetMapping("/{id}")
    public Result<Student> getById(@PathVariable Long id) {
        Student student = studentService.getById(id);
        if (student == null) {
            return Result.fail(404, "学籍不存在");
        }
        return Result.success(student);
    }

    @PostMapping
    public Result<Student> create(@RequestBody Student student) {
        try {
            Student saved = studentService.create(student);
            return Result.success(saved);
        } catch (IllegalArgumentException e) {
            return Result.fail(400, e.getMessage());
        }
    }

    @PutMapping("/{id}")
    public Result<Student> update(@PathVariable Long id, @RequestBody Student student) {
        try {
            Student updated = studentService.update(id, student);
            if (updated == null) {
                return Result.fail(404, "学籍不存在");
            }
            return Result.success(updated);
        } catch (IllegalArgumentException e) {
            return Result.fail(400, e.getMessage());
        }
    }

    @DeleteMapping("/{id}")
    public Result<Void> delete(@PathVariable Long id) {
        boolean ok = studentService.delete(id);
        if (!ok) {
            return Result.fail(404, "学籍不存在");
        }
        return Result.success(null);
    }

    @GetMapping("/status-options")
    public Result<List<String>> statusOptions() {
        return Result.success(studentService.getStatusOptions());
    }
}
