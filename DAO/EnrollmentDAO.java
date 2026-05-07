/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DAO;




import Config.Database;
import java.sql.*;
import java.util.ArrayList;
import Models.Enrollment;

public class EnrollmentDAO {

    public ArrayList<Enrollment> getAllEnrollments() {
        ArrayList<Enrollment> list = new ArrayList<>();

        try {
            Connection con = Database.getConnection();
            String sql = "SELECT * FROM enrollment";
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(sql);

            while (rs.next()) {
                list.add(new Enrollment(
                        rs.getInt("id"),
                        rs.getInt("student_id"),
                        rs.getInt("course_id"),
                        rs.getString("enrollment_date")
                ));
            }

            con.close();
        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    public boolean isDuplicate(int studentId, int courseId) {
        try {
            Connection con = Database.getConnection();
            String sql = "SELECT * FROM enrollment WHERE student_id=? AND course_id=?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, studentId);
            ps.setInt(2, courseId);

            ResultSet rs = ps.executeQuery();
            boolean found = rs.next();

            con.close();
            return found;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }

    public void addEnrollment(int studentId, int courseId, String date) {
        try {
            Connection con = Database.getConnection();
            String sql = "INSERT INTO enrollment(student_id, course_id, enrollment_date) VALUES (?, ?, ?)";
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, studentId);
            ps.setInt(2, courseId);
            ps.setString(3, date);

            ps.executeUpdate();
            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void updateEnrollment(int id, int studentId, int courseId, String date) {
        try {
            Connection con = Database.getConnection();
            String sql = "UPDATE enrollment SET student_id=?, course_id=?, enrollment_date=? WHERE id=?";
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, studentId);
            ps.setInt(2, courseId);
            ps.setString(3, date);
            ps.setInt(4, id);

            ps.executeUpdate();
            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void deleteEnrollment(int id) {
        try {
            Connection con = Database.getConnection();
            String sql = "DELETE FROM enrollment WHERE id=?";
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, id);

            ps.executeUpdate();
            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}