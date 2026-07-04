/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package library.auth.com;


public class Login {
    
    private int Id;
    private String Name;
    private String Email;
    private String Pwd;

    private int BookId;
    private int EnrollmentId;

    public Login() {
    }

    public Login(int Id, String Name, String Email, String Pwd, int BookId, int EnrollmentId) {
        this.Id = Id;
        this.Name = Name;
        this.Email = Email;
        this.Pwd = Pwd;
        this.BookId = BookId;
        this.EnrollmentId = EnrollmentId;
    }

    public int getId() {
        return Id;
    }

    public String getName() {
        return Name;
    }

    public String getEmail() {
        return Email;
    }

    public String getPwd() {
        return Pwd;
    }

    public int getBookId() {
        return BookId;
    }

    public int getEnrollmentId() {
        return EnrollmentId;
    }

    public void setId(int Id) {
        this.Id = Id;
    }

    public void setName(String Name) {
        this.Name = Name;
    }

    public void setEmail(String Email) {
        this.Email = Email;
    }

    public void setPwd(String Pwd) {
        this.Pwd = Pwd;
    }

    public void setBookId(int BookId) {
        this.BookId = BookId;
    }

    public void setEnrollmentId(int EnrollmentId) {
        this.EnrollmentId = EnrollmentId;
    }

    
}
