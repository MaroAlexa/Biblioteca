/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package library.mylibrary.com;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import library.book.com.Book;
import library.database.com.Database;

public class MyLibraryDAO {
    
        public List<Book> getMyBooks(int userId) {
            List<Book> list = new ArrayList<>();

            String sql = "SELECT DISTINCT b.* FROM enrollment e " +
                         "INNER JOIN books b ON e.bookId = b.bookId " +
                         "WHERE e.userId = ?";

            try {
                Database db = new Database(); 
                try (PreparedStatement ps = db.getConnection().prepareStatement(sql)) {
                    ps.setInt(1, userId);
                    try (ResultSet rs = ps.executeQuery()) {
                        while (rs.next()) {
                            Book b = new Book();

                            b.setId(rs.getInt("bookId")); 

                            b.setTitle(rs.getString("title"));
                            b.setAuthor(rs.getString("author"));
                            b.setCategory(rs.getString("category"));
                            b.setDescription(rs.getString("description"));
                            b.setPhoto(rs.getString("photo"));

                            list.add(b);
                        }
                    }
                }
            } catch (SQLException ex) {

            }

            return list;
        }
                public boolean removeBook(int userId, int bookId) {
                String sql = "DELETE FROM enrollment WHERE userId = ? AND bookId = ?";

                try {
                    Database db = new Database();
                    try (PreparedStatement ps = db.getConnection().prepareStatement(sql)) {
                        ps.setInt(1, userId);
                        ps.setInt(2, bookId);

                        int rowsAffected = ps.executeUpdate();
                        return rowsAffected > 0; 
                    }
                } catch (SQLException ex) {

                    return false;
                }
            }

        public boolean addBook(int userId, int bookId) {
            String sql = "INSERT INTO enrollment (userId, bookId) VALUES (?, ?)";
            

            try {
                library.database.com.Database db = new library.database.com.Database();

                if (db.getConnection() == null) {
                    
                    return false;
                }

                try (PreparedStatement ps = db.getConnection().prepareStatement(sql)) {
                    ps.setInt(1, userId);
                    ps.setInt(2, bookId);

                    int rowsAffected = ps.executeUpdate();
                    
                    return rowsAffected > 0;
                }
            } catch (SQLException ex) {

                return false;
            }
        }

}