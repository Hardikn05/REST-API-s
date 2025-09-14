package com.learningbackend.springboot.LearningRestApi.RestAPIFramework.service;

import com.learningbackend.springboot.LearningRestApi.RestAPIFramework.dto.AddStudentDto;
import com.learningbackend.springboot.LearningRestApi.RestAPIFramework.dto.StudentDto;

import java.util.List;
import java.util.Map;

public interface StudentService {

    List<StudentDto> getAllStudents();

    StudentDto getStudentById(Long id);

    StudentDto createNewStudent(AddStudentDto addStudentDto);

    void deleteStudentById(Long id);

    StudentDto updateStudentById(Long id, AddStudentDto addStudentDto);

    StudentDto updatePartialStudentById(Long id, Map<String, Object> updates);
}
