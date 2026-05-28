package com.re.examss06.mapper.impl;

import com.re.examss06.dto.request.StudentRequestDto;
import com.re.examss06.dto.response.StudentResponseDto;
import com.re.examss06.entity.Student;
import com.re.examss06.mapper.StudentMapper;
import org.springframework.stereotype.Component;

@Component
public class StudentMapperImpl implements StudentMapper {
    @Override
    public StudentResponseDto toDto(Student student) {
        if (student == null) return null;
        return StudentResponseDto.builder()
                .fullName(student.getFullName())
                .email(student.getEmail())
                .gpa(student.getGpa())
                .build();
    }

    @Override
    public Student toEntity(StudentRequestDto studentRequestDto) {
        if (studentRequestDto == null) return null;
        return Student.builder()
                .fullName(studentRequestDto.getFullName())
                .email(studentRequestDto.getEmail())
                .gpa(studentRequestDto.getGpa())
                .build();
    }
}
