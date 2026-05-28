package com.re.examss06.service;

import com.re.examss06.dto.request.StudentRequestDto;
import com.re.examss06.dto.response.StudentResponseDto;
import com.re.examss06.entity.Student;
import com.re.examss06.mapper.StudentMapper;
import com.re.examss06.repository.StudentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@Service
@RequiredArgsConstructor
public class StudentService {
    private final StudentMapper studentMapper;
    private final StudentRepository studentRepository;

    public List<StudentResponseDto> getAllStudents() {
        return studentRepository.findAll().stream().map(studentMapper::toDto).toList();
    }

    public StudentResponseDto getStudentById(Long id) {
        return studentMapper.toDto(studentRepository.getStudentById((id)));
    }

    public StudentResponseDto postStudent(StudentRequestDto student) {
        return studentMapper.toDto(studentRepository.save(studentMapper.toEntity(student)));
    }

    public StudentResponseDto putStudent(Long id, StudentRequestDto student) {
        if (studentRepository.getStudentById(id) == null) return null;
        return studentMapper.toDto(studentRepository.save(studentMapper.toEntity(student)));
    }

    public StudentResponseDto patchStudent(Long id, StudentRequestDto student) {
        if (studentRepository.getStudentById(id) == null) return null;
        return studentMapper.toDto(studentRepository.save(studentMapper.toEntity(student)));
    }

    public boolean deleteStudentById(Long id) {
        if (studentRepository.getStudentById(id) == null) return false;
        studentRepository.deleteById(id);
        return true;
    }
}
