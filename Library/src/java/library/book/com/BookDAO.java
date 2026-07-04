/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package library.book.com;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import library.database.com.Database;


public class BookDAO {
public List<Book> getAll() {
    try {
        List<Book> bookList = new ArrayList<>();
        Database db = new Database();
        PreparedStatement pstmt = db.getConnection().prepareStatement("SELECT * FROM books;");
        ResultSet rs = pstmt.executeQuery();

        while (rs.next()) {
            Book book = new Book();
            book.setId(rs.getInt("bookId"));
            book.setTitle(rs.getString("title"));
            book.setAuthor(rs.getString("author"));
            book.setDescription(rs.getString("description"));
            book.setCategory(rs.getString("category"));
            book.setPhoto(rs.getString("photo"));
            bookList.add(book);
        }

        return bookList;

    } catch (SQLException ex) {
        System.getLogger(BookDAO.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        return null;
    }
}    
}
