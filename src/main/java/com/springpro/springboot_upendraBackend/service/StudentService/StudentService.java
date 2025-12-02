package com.springpro.springboot_upendraBackend.service.StudentService;



import com.springpro.springboot_upendraBackend.entity.StudentEntity.StudentEntity;

import java.util.List;

public interface StudentService {
    StudentEntity saveStudent(StudentEntity entity);

    List<StudentEntity> getStudents();

    void updateStudent(Integer id);

    void deletStudent(Integer id);


}
