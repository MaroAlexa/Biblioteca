/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package library.enrollment.com;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import library.database.com.Database;

class EnrollmentDAO {
public List<Integer> getEnrollmentDetails(int userId, int enrollmentId) {
        try {
            List<Integer> bookList = new ArrayList<>();
            Database db = new Database();

            String sql = "SELECT bookId FROM enrollment WHERE userId = ? AND enrollmentId = ?";

            PreparedStatement pstmt = db.getConnection().prepareStatement(sql);
            pstmt.setInt(1, userId);
            pstmt.setInt(2, enrollmentId);

            ResultSet rs = pstmt.executeQuery();

            while (rs.next()) {
                bookList.add(rs.getInt("bookId"));
            }

            return bookList;

        } catch (SQLException ex) {
            System.getLogger(EnrollmentDAO.class.getName())
                  .log(System.Logger.Level.ERROR, (String) null, ex);
            return null;
        }
    }

    public void insertEnrollment(int userId, int bookId) {
        try {
            Database db = new Database();

            PreparedStatement pstmt = db.getConnection().prepareStatement(
                "INSERT INTO enrollment (userId, bookId) VALUES (?, ?)"
            );

            pstmt.setInt(1, userId);
            pstmt.setInt(2, bookId);

            pstmt.executeUpdate();

        } catch (SQLException ex) {
            System.getLogger(EnrollmentDAO.class.getName())
                  .log(System.Logger.Level.ERROR, (String) null, ex);
        }
    }

    public void deleteEnrollment(int enrollmentId, int bookId) {
        try {
            Database db = new Database();

            PreparedStatement pstmt = db.getConnection().prepareStatement(
                "DELETE FROM enrollment WHERE enrollmentId = ?"
            );

            pstmt.setInt(1, enrollmentId);

            pstmt.executeUpdate();

        } catch (SQLException ex) {
            System.getLogger(EnrollmentDAO.class.getName())
                  .log(System.Logger.Level.ERROR, (String) null, ex);
        }
    }
}