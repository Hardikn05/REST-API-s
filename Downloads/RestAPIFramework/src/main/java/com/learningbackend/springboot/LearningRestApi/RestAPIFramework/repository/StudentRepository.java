package com.learningbackend.springboot.LearningRestApi.RestAPIFramework.repository;

import com.learningbackend.springboot.LearningRestApi.RestAPIFramework.dto.StudentDto;
import com.learningbackend.springboot.LearningRestApi.RestAPIFramework.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface StudentRepository extends JpaRepository<Student,Long> {

}
