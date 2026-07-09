package com.jdbc.repository.impl;

import com.jdbc.connection.DBConnectionUtil;
import com.jdbc.dto.StudentDTO;
import com.jdbc.enums.CourseType;
import com.jdbc.enums.Gender;
import com.jdbc.enums.Grade;
import com.jdbc.repository.StudentRepository;

import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class StudentRepositoryImpl implements StudentRepository {
    @Override
    public boolean addStudent(StudentDTO s) {

        String sql = "INSERT INTO student VALUES(?,?,?,?,?,?,?,?,?,?,?,?,?)";

        try (
                Connection con = DBConnectionUtil.getConnection();

                PreparedStatement ps = con.prepareStatement(sql)
        ) {

            ps.setInt(1, s.getId());

            ps.setString(2, s.getFirstName());

            ps.setString(3, s.getLastName());

            ps.setString(4, s.getGender().name());

            ps.setString(5, s.getCity());

            ps.setString(6, s.getState());

            ps.setString(7, s.getMobileNumber());

            ps.setString(8, s.getEmailId());

            ps.setInt(9, s.getCourseId());

            ps.setString(10, s.getCourseName());

            ps.setDate(11, Date.valueOf(s.getEnrollmentDate()));

            ps.setString(12, s.getCourseType().name());

            ps.setString(13, s.getGrade().name());

            return ps.executeUpdate() > 0;

        }

        catch (SQLException e) {

            e.printStackTrace();

        }

        return false;

    }
    @Override
    public StudentDTO getStudentById(int id) {

        String sql = "SELECT * FROM student WHERE id=?";

        try (
                Connection con = DBConnectionUtil.getConnection();

                PreparedStatement ps = con.prepareStatement(sql)
        ) {

            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                StudentDTO s = new StudentDTO();

                s.setId(rs.getInt("id"));
                s.setFirstName(rs.getString("first_name"));
                s.setLastName(rs.getString("last_name"));
                s.setGender(Gender.valueOf(rs.getString("gender")));
                s.setCity(rs.getString("city"));
                s.setState(rs.getString("state"));
                s.setMobileNumber(rs.getString("mobile_number"));
                s.setEmailId(rs.getString("email_id"));
                s.setCourseId(rs.getInt("course_id"));
                s.setCourseName(rs.getString("course_name"));
                s.setEnrollmentDate(
                        rs.getDate("enrollment_date").toLocalDate()
                );
                s.setCourseType(
                        CourseType.valueOf(
                                rs.getString("course_type")
                        )
                );
                s.setGrade(
                        Grade.valueOf(
                                rs.getString("grade")
                        )
                );

                return s;

            }

        }

        catch (SQLException e) {

            e.printStackTrace();

        }

        return null;

    }
    @Override
    public boolean deleteStudent(int id) {

        String sql = "DELETE FROM student WHERE id=?";

        try (
                Connection con = DBConnectionUtil.getConnection();

                PreparedStatement ps = con.prepareStatement(sql)
        ) {

            ps.setInt(1, id);

            return ps.executeUpdate() > 0;

        }

        catch (SQLException e) {

            e.printStackTrace();

        }

        return false;

    }
    @Override
    public boolean updateCourse(StudentDTO s) {

        String sql = """
            UPDATE student
            SET course_id=?,
                course_name=?,
                course_type=?,
                grade=?
            WHERE id=?
            """;

        try (
                Connection con = DBConnectionUtil.getConnection();

                PreparedStatement ps = con.prepareStatement(sql)
        ) {

            ps.setInt(1, s.getCourseId());

            ps.setString(2, s.getCourseName());

            ps.setString(3, s.getCourseType().name());

            ps.setString(4, s.getGrade().name());

            ps.setInt(5, s.getId());

            return ps.executeUpdate() > 0;

        }

        catch (SQLException e) {

            e.printStackTrace();

        }

        return false;

    }
    @Override
    public List<StudentDTO> getAllStudents() {

        List<StudentDTO> list = new ArrayList<>();

        String sql = "SELECT * FROM student";

        try (
                Connection con = DBConnectionUtil.getConnection();

                PreparedStatement ps = con.prepareStatement(sql);

                ResultSet rs = ps.executeQuery()
        ) {

            while (rs.next()) {

                StudentDTO s = new StudentDTO();

                s.setId(rs.getInt("id"));
                s.setFirstName(rs.getString("first_name"));
                s.setLastName(rs.getString("last_name"));
                s.setGender(Gender.valueOf(rs.getString("gender")));
                s.setCity(rs.getString("city"));
                s.setState(rs.getString("state"));
                s.setMobileNumber(rs.getString("mobile_number"));
                s.setEmailId(rs.getString("email_id"));
                s.setCourseId(rs.getInt("course_id"));
                s.setCourseName(rs.getString("course_name"));
                s.setEnrollmentDate(rs.getDate("enrollment_date").toLocalDate());
                s.setCourseType(CourseType.valueOf(rs.getString("course_type")));
                s.setGrade(Grade.valueOf(rs.getString("grade")));

                list.add(s);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return list;
    }
    @Override
    public StudentDTO getStudentByEmailAndDate(String email, LocalDate date) {

        String sql = "SELECT * FROM student WHERE email_id=? AND enrollment_date=?";

        try (
                Connection con = DBConnectionUtil.getConnection();

                PreparedStatement ps = con.prepareStatement(sql)
        ) {

            ps.setString(1, email);

            ps.setDate(2, Date.valueOf(date));

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                StudentDTO s = new StudentDTO();

                s.setId(rs.getInt("id"));
                s.setFirstName(rs.getString("first_name"));
                s.setLastName(rs.getString("last_name"));
                s.setGender(Gender.valueOf(rs.getString("gender")));
                s.setCity(rs.getString("city"));
                s.setState(rs.getString("state"));
                s.setMobileNumber(rs.getString("mobile_number"));
                s.setEmailId(rs.getString("email_id"));
                s.setCourseId(rs.getInt("course_id"));
                s.setCourseName(rs.getString("course_name"));
                s.setEnrollmentDate(rs.getDate("enrollment_date").toLocalDate());
                s.setCourseType(CourseType.valueOf(rs.getString("course_type")));
                s.setGrade(Grade.valueOf(rs.getString("grade")));

                return s;
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return null;
    }
}