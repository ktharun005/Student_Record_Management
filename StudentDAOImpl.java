package com.student.dao;

import com.student.model.Student;
import com.student.util.DatabaseConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class StudentDAOImpl implements StudentDAO {

    // 1. ADD STUDENT
    @Override
    public boolean addStudent(Student student) {
        try {
            Connection con = DatabaseConnection.getConnection();
            String sql = "INSERT INTO students (name, department) VALUES (?, ?)";
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, student.getName());
            ps.setString(2, student.getDepartment());

            int result = ps.executeUpdate();
            con.close();
            return result > 0;
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
            return false;
        }
    }

    // 2. FIND STUDENT BY ID
    @Override
    public Student getStudentById(int id) {
        try {
            Connection con = DatabaseConnection.getConnection();
            String sql = "SELECT * FROM students WHERE id = ?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                int sId = rs.getInt("id");
                String name = rs.getString("name");
                String dept = rs.getString("department");

                Student student = new Student(sId, name, dept);
                con.close();
                return student;
            }
            con.close();
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
        return null;
    }

    // 3. GET ALL STUDENTS
    @Override
    public List<Student> getAllStudents() {
        List<Student> list = new ArrayList<>();
        try {
            Connection con = DatabaseConnection.getConnection();
            String sql = "SELECT * FROM students";
            Statement stmt = con.createStatement();
            ResultSet rs = stmt.executeQuery(sql);

            while (rs.next()) {
                int id = rs.getInt("id");
                String name = rs.getString("name");
                String dept = rs.getString("department");

                Student student = new Student(id, name, dept);
                list.add(student);
            }
            con.close();
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
        return list;
    }

    // 4. UPDATE STUDENT
    @Override
    public boolean updateStudent(Student student) {
        try {
            Connection con = DatabaseConnection.getConnection();
            String sql = "UPDATE students SET name = ?, department = ? WHERE id = ?";
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, student.getName());
            ps.setString(2, student.getDepartment());
            ps.setInt(3, student.getId());

            int result = ps.executeUpdate();
            con.close();
            return result > 0;
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
            return false;
        }
    }

    // 5. DELETE STUDENT
    @Override
    public boolean deleteStudent(int id) {
        try {
            Connection con = DatabaseConnection.getConnection();
            String sql = "DELETE FROM students WHERE id = ?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, id);

            int result = ps.executeUpdate();
            con.close();
            return result > 0;
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
            return false;
        }
    }
}






