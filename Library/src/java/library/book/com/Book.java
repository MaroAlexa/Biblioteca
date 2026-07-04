/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package library.book.com;

/**
 *
 * @author alexa
 */
public class Book {

    private int Id;
    private String Title;
    private String Author;
    private String Description;
    private String Category;
    private String Photo;

    public Book() {
    }

    public Book(int Id, String Title, String Author, String Description, String Category, String Photo) {
        this.Id = Id;
        this.Title = Title;
        this.Author = Author;
        this.Description = Description;
        this.Category = Category;
        this.Photo = Photo;
    }

    public int getId() {
        return Id;
    }

    public String getTitle() {
        return Title;
    }

    public String getAuthor() {
        return Author;
    }

    public String getDescription() {
        return Description;
    }

    public String getCategory() {
        return Category;
    }

    public String getPhoto() {
        return Photo;
    }

    public void setId(int Id) {
        this.Id = Id;
    }

    public void setTitle(String Title) {
        this.Title = Title;
    }

    public void setAuthor(String Author) {
        this.Author = Author;
    }

    public void setDescription(String Description) {
        this.Description = Description;
    }

    public void setCategory(String Category) {
        this.Category = Category;
    }

    public void setPhoto(String Photo) {
        this.Photo = Photo;
    }

    
}
