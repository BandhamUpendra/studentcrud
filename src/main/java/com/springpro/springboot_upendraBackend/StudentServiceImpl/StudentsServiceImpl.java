package com.springpro.springboot_upendraBackend.StudentServiceImpl;

import com.springpro.springboot_upendraBackend.entity.StudentEntity.StudentEntity;
import com.springpro.springboot_upendraBackend.repository.StudentRepository.StudentRepository;
import com.springpro.springboot_upendraBackend.service.StudentService.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class StudentsServiceImpl implements StudentService {
    @Autowired
    StudentRepository studentRepository;

    @Override
    public StudentEntity saveStudent(StudentEntity entity) {

        return (StudentEntity) studentRepository.save(entity);
    }

    @Override
    public List<StudentEntity> getStudents() {
            List<StudentEntity> students = studentRepository.findAll();


            return students;
        }

    @Override
    public void updateStudent(Integer id) {
        studentRepository.update(id);
    }


    @Override
    public void deletStudent(Integer id)
    {
        studentRepository.deleteStudent(id);
    }


}