package com.learningbackend.springboot.LearningRestApi.RestAPIFramework.controller;

import com.learningbackend.springboot.LearningRestApi.RestAPIFramework.dto.AddStudentDto;
import com.learningbackend.springboot.LearningRestApi.RestAPIFramework.dto.StudentDto;
import com.learningbackend.springboot.LearningRestApi.RestAPIFramework.entity.Student;
import com.learningbackend.springboot.LearningRestApi.RestAPIFramework.repository.StudentRepository;
import com.learningbackend.springboot.LearningRestApi.RestAPIFramework.service.StudentService;
import jakarta.validation.Valid;
import jakarta.websocket.server.PathParam;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequiredArgsConstructor
@RequestMapping("/students")
public class StudentController {

    private final StudentService studentService;

    @GetMapping
    public ResponseEntity<List<StudentDto>> getAllStudent(){
//        return ResponseEntity.status(HttpStatus.OK).body(studentService.getAllStudents());
        return ResponseEntity.ok(studentService.getAllStudents());
    }

    @GetMapping("/{id}")
    public ResponseEntity<StudentDto> getStudentById(@PathVariable Long id){
//        return ResponseEntity.status(HttpStatus.OK).body(studentService.getStudentById(id));
        return ResponseEntity.ok(studentService.getStudentById(id));
    }

    @PostMapping
    public ResponseEntity<StudentDto> createNewStudent(@RequestBody @Valid AddStudentDto addStudentDto)
    {
        return ResponseEntity.status(HttpStatus.CREATED).body(studentService.createNewStudent(addStudentDto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteStudentById(@PathVariable Long id)
    {
        studentService.deleteStudentById(id);
        return ResponseEntity.noContent().build();
    }

    @PutMapping("/{id}")
    public ResponseEntity<StudentDto> updateStudentById(@PathVariable Long id,@RequestBody AddStudentDto addStudentDto)
    {
        return ResponseEntity.ok(studentService.updateStudentById(id,addStudentDto));
    }

    @PatchMapping("/{id}")
    public ResponseEntity<StudentDto> updatePartialStudent(@PathVariable Long id, @RequestBody Map<String,Object> updates)
    {
        return ResponseEntity.ok(studentService.updatePartialStudentById(id,updates));
    }


}
