package com.re.examss06.controller;

import com.re.examss06.dto.request.StudentRequestDto;
import com.re.examss06.dto.response.StudentResponseDto;
import com.re.examss06.mapper.StudentMapper;
import com.re.examss06.repository.StudentRepository;
import com.re.examss06.service.StudentService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequiredArgsConstructor
@RequestMapping("/api/students")
public class StudentController {
    private final StudentService studentService;

    @GetMapping
    public ResponseEntity<List<StudentResponseDto>> getStudents() {
        return ResponseEntity.ok(studentService.getAllStudents());
    }

    @GetMapping("/{id}")
    public ResponseEntity<StudentResponseDto> getStudentById(@PathVariable Long id) {
        StudentResponseDto studentResponseDto = studentService.getStudentById(id);
        if (studentResponseDto == null)  return ResponseEntity.notFound().build();
        return ResponseEntity.ok(studentResponseDto);
    }

    @PostMapping
    public ResponseEntity<StudentResponseDto> saveStudent(@RequestBody StudentRequestDto studentRequestDto) {
        StudentResponseDto postStudent = studentService.postStudent(studentRequestDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(postStudent);
    }

    @PutMapping("/{id}")
    public ResponseEntity<StudentResponseDto> updateStudent(@PathVariable Long id ,@RequestBody StudentRequestDto studentRequestDto) {
        StudentResponseDto studentResponseDto = studentService.putStudent(id, studentRequestDto);
        if (studentResponseDto == null)   return ResponseEntity.notFound().build();
        return ResponseEntity.ok(studentResponseDto);
    }

    @PatchMapping("/{id}")
    public ResponseEntity<StudentResponseDto> patchStudent(@PathVariable Long id ,@RequestBody StudentRequestDto studentRequestDto) {
        StudentResponseDto studentResponseDto = studentService.patchStudent(id, studentRequestDto);
        if (studentResponseDto == null)   return ResponseEntity.notFound().build();
        return ResponseEntity.ok(studentResponseDto);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<StudentResponseDto> deleteStudent(@PathVariable Long id) {
        boolean isDel = studentService.deleteStudentById(id);
        if (isDel)  return ResponseEntity.noContent().build();
        return ResponseEntity.notFound().build();
    }
}
