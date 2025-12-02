package com.springpro.springboot_upendraBackend.controller;


import com.springpro.springboot_upendraBackend.entity.StudentEntity.StudentEntity;
import com.springpro.springboot_upendraBackend.service.StudentService.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@RestController

@RequestMapping("/students")
public class StudentController {
    @Autowired
    private com.springpro.springboot_upendraBackend.service.StudentService.StudentService studentService;

    @PostMapping("/save")
    public ResponseEntity<StudentEntity> saveStudent(@RequestBody StudentEntity entity) {
        StudentEntity savedStudent = studentService.saveStudent(entity);
        return ResponseEntity.ok(savedStudent);
    }
    @GetMapping("/getstudents")
    public ResponseEntity<List<StudentEntity>> getStudents(){
        List<StudentEntity> getStudents =studentService.getStudents();
        return ResponseEntity.ok(getStudents);
    }
    @PutMapping("/update/{id}")
    public ResponseEntity<String> updateStudents (@PathVariable Integer id){
        studentService.updateStudent(id);
        return ResponseEntity.ok("updated successfully");
    }
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> deleteStudent(@PathVariable Integer id){
        studentService.deletStudent(id);
        return ResponseEntity.ok("deleted successfully");
    }



}
