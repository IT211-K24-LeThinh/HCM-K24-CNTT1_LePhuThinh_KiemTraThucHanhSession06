package com.re.examss06.mapper;

import com.re.examss06.dto.request.StudentRequestDto;
import com.re.examss06.dto.response.StudentResponseDto;
import com.re.examss06.entity.Student;
import org.springframework.stereotype.Component;

public interface StudentMapper {
    StudentResponseDto toDto(Student student);
    Student toEntity(StudentRequestDto studentRequestDto);
}
