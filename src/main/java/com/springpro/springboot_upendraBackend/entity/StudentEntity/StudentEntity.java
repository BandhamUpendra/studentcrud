package com.springpro.springboot_upendraBackend.entity.StudentEntity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Entity
@Data
@Table(name = "student")
public class StudentEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "mark")
    private Integer mark;

    @Column(name = "name")
    private String name;

    @Column(name = "cls")
    private Integer cls;

    @Column(name = "village")
    private String village;
    @Column(name="email")
    private String email;
    @Column(name ="gender")
    private String gender;

    public String getEmail() {
        return email;
    }
}
