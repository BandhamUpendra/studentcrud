package com.springpro.springboot_upendraBackend.repository.StudentRepository;

import com.springpro.springboot_upendraBackend.entity.StudentEntity.StudentEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

@Repository

public interface StudentRepository extends JpaRepository<StudentEntity, Integer> {


    @Modifying
    @Transactional
    @Query("UPDATE StudentEntity s SET s.cls =9 WHERE s.id = :id")
    void update(@Param("id") Integer id);

    @Modifying
    @Transactional
    @Query("DELETE FROM StudentEntity s WHERE s.id = :id")
    void deleteStudent( @Param("id") Integer id);
}

