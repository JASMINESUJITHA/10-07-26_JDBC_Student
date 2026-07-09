package com.jdbc.main;

import java.time.LocalDate;
import java.util.List;
import java.util.Scanner;

import com.jdbc.dto.StudentDTO;
import com.jdbc.enums.CourseType;
import com.jdbc.enums.Gender;
import com.jdbc.enums.Grade;
import com.jdbc.service.StudentService;
import com.jdbc.service.impl.StudentServiceImpl;
import com.jdbc.util.InputUtil;

public class App {

    static Scanner sc = InputUtil.getScanner();

    static StudentService service = new StudentServiceImpl();

    public static void main(String[] args) {

        while (true) {

            System.out.println("\n===== STUDENT ENROLLMENT SYSTEM =====");

            System.out.println("1. Add Student");
            System.out.println("2. Fetch Student By ID");
            System.out.println("3. Update Course");
            System.out.println("4. Delete Student");
            System.out.println("5. Fetch All Students");
            System.out.println("6. Search By Email & Date");
            System.out.println("7. Exit");

            System.out.print("Enter Choice : ");

            int choice = Integer.parseInt(sc.nextLine());

            switch (choice) {

                case 1:
                    addStudent();
                    break;

                case 2:
                    fetchById();
                    break;

                case 3:
                    updateCourse();
                    break;

                case 4:
                    deleteStudent();
                    break;

                case 5:
                    fetchAllStudents();
                    break;

                case 6:
                    searchByEmailAndDate();
                    break;

                case 7:
                    System.out.println("Thank You!");
                    System.exit(0);

                default:
                    System.out.println("Invalid Choice");

            }

        }

    }

    private static void addStudent() {

        StudentDTO s = new StudentDTO();

        System.out.print("ID : ");
        s.setId(Integer.parseInt(sc.nextLine()));

        System.out.print("First Name : ");
        s.setFirstName(sc.nextLine());

        System.out.print("Last Name : ");
        s.setLastName(sc.nextLine());

        System.out.print("Gender (MALE/FEMALE/OTHER): ");
        s.setGender(Gender.valueOf(sc.nextLine().toUpperCase()));

        System.out.print("City : ");
        s.setCity(sc.nextLine());

        System.out.print("State : ");
        s.setState(sc.nextLine());

        System.out.print("Mobile : ");
        s.setMobileNumber(sc.nextLine());

        System.out.print("Email : ");
        s.setEmailId(sc.nextLine());

        System.out.print("Course ID : ");
        s.setCourseId(Integer.parseInt(sc.nextLine()));

        System.out.print("Course Name : ");
        s.setCourseName(sc.nextLine());

        LocalDate date = InputUtil.readDate();
        s.setEnrollmentDate(date);

        System.out.print("Course Type (ONLINE/OFFLINE): ");
        s.setCourseType(
                CourseType.valueOf(sc.nextLine().toUpperCase()));

        System.out.print("Grade (A/B/C/D/F): ");
        s.setGrade(
                Grade.valueOf(sc.nextLine().toUpperCase()));

        boolean result = service.addStudent(s);

        if (result)
            System.out.println("Student Added Successfully.");
        else
            System.out.println("Failed.");
    }

    private static void fetchById() {

        System.out.print("Enter ID : ");

        int id = Integer.parseInt(sc.nextLine());

        StudentDTO s = service.getStudentById(id);

        System.out.println(s);

    }

    private static void updateCourse() {

        StudentDTO s = new StudentDTO();

        System.out.print("Student ID : ");
        s.setId(Integer.parseInt(sc.nextLine()));

        System.out.print("Course ID : ");
        s.setCourseId(Integer.parseInt(sc.nextLine()));

        System.out.print("Course Name : ");
        s.setCourseName(sc.nextLine());

        System.out.print("Course Type : ");
        s.setCourseType(
                CourseType.valueOf(sc.nextLine().toUpperCase()));

        System.out.print("Grade : ");
        s.setGrade(
                Grade.valueOf(sc.nextLine().toUpperCase()));

        if (service.updateCourse(s))
            System.out.println("Updated Successfully");
        else
            System.out.println("Update Failed");
    }

    private static void deleteStudent() {

        System.out.print("Enter ID : ");

        int id = Integer.parseInt(sc.nextLine());

        if (service.deleteStudent(id))
            System.out.println("Deleted Successfully");
    }

    private static void fetchAllStudents() {

        List<StudentDTO> list = service.getAllStudents();

        for (StudentDTO s : list) {

            System.out.println(s);

        }

    }

    private static void searchByEmailAndDate() {

        System.out.print("Email : ");

        String email = sc.nextLine();

        LocalDate date = InputUtil.readDate();

        StudentDTO s =
                service.getStudentByEmailAndDate(
                        email,
                        date
                );

        System.out.println(s);

    }
}