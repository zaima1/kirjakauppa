package hh.sof.bookstore.domain;

import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;

@Entity
public class Category {
    @Id
    private Long categoryid;
    private String name;

    @OneToMany(cascade = CascadeType.ALL, mappedBy = "category")
    private List<Book> books;
    
    public Category() {
    }



    public Category(Long categoryid, String name) {
        this.categoryid = categoryid;
        this.name = name;
    }



    public Long getCategoryid() {
        return categoryid;
    }
  public List<Book> getBooks() {
        return books;
    }



    public void setBooks(List<Book> books) {
        this.books = books;
    }



    public void setCategoryid(Long categoryid) {
        this.categoryid = categoryid;
    }



    public String getName() {
        return name;
    }



    public void setName(String name) {
        this.name = name;
    }



    @Override
    public String toString() {
        return "Category [categoryid=" + categoryid + ", name=" + name + "]";
    }



  
    
}
