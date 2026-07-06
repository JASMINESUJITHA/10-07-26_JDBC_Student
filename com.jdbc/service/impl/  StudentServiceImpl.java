package com.jdbc.service.impl;

import java.time.LocalDate;
import java.util.List;

import com.jdbc.dto.StudentDTO;
import com.jdbc.exception.StudentNotFoundException;
import com.jdbc.repository.StudentRepository;
import com.jdbc.repository.impl.StudentRepositoryImpl;
import com.jdbc.service.StudentService;

public class StudentServiceImpl implements StudentService {

    StudentRepository repository = new StudentRepositoryImpl();

    @Override
    public boolean addStudent(StudentDTO student) {
        return repository.addStudent(student);
    }
    @Override
    public StudentDTO getStudentById(int id) {

        StudentDTO student = repository.getStudentById(id);

        if(student == null) {
            throw new StudentNotFoundException("Student not found.");
        }

        return student;
    }
    @Override
    public boolean updateCourse(StudentDTO student) {
        return repository.updateCourse(student);
    }
    @Override
    public boolean deleteStudent(int id) {

        if(repository.getStudentById(id)==null) {
            throw new StudentNotFoundException("Student not found.");
        }

        return repository.deleteStudent(id);

    }
    @Override
    public List<StudentDTO> getAllStudents() {
        return repository.getAllStudents();
    }
    @Override
    public StudentDTO getStudentByEmailAndDate(String email, LocalDate date) {

        StudentDTO student =
                repository.getStudentByEmailAndDate(email, date);

        if(student==null) {
            throw new StudentNotFoundException(
                    "Student not found."
            );
        }

        return student;

    }
}