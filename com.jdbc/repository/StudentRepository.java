package com.jdbc.repository;

import java.time.LocalDate;
import java.util.List;

import com.jdbc.dto.StudentDTO;

public interface StudentRepository {

    boolean addStudent(StudentDTO student);

    StudentDTO getStudentById(int id);

    boolean updateCourse(StudentDTO student);

    boolean deleteStudent(int id);

    List<StudentDTO> getAllStudents();

    StudentDTO getStudentByEmailAndDate(
            String email,
            LocalDate date
    );

}