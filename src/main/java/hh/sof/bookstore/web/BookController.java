package hh.sof.bookstore.web;

import java.util.Optional;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import hh.sof.bookstore.domain.Book;
import hh.sof.bookstore.domain.BookReposatory;
import hh.sof.bookstore.domain.CategoryRepository;

@Controller
public class BookController {

    private final CategoryRepository categoryRepository;
    
    private final BookReposatory bookReposatory;

    BookController(BookReposatory bookReposatory, CategoryRepository categoryRepository) {
        this.bookReposatory = bookReposatory;
        this.categoryRepository = categoryRepository;
    }

    @GetMapping("/booklist")
    public String listBooks(Model model){
        model.addAttribute("book",bookReposatory.findAll());
        return "booklist"; // booklist.html
    }

    @GetMapping("/addbook")
    public String addBook(Model model){
        model.addAttribute("book", new Book());
        model.addAttribute("categories", categoryRepository.findAll());
        return"addbook";
    }

   
      @PostMapping("/savebook")
        public String savebook(@ModelAttribute Book book, Model model){
            bookReposatory.save(book);
          model.addAttribute("book", book);
            return "redirect:/booklist"; 
        }
        @GetMapping("/delete/{id}")
        @PreAuthorize("hasAuthority('ADMIN')")
        public String deleteBook(@PathVariable("id") Long bookid, Model model){
            bookReposatory.deleteById(bookid);
            return "redirect:../booklist";
        }
        @GetMapping("/update/{id}")
        public String updateBook(@PathVariable("id") Long bookid, Model model){
            Book book = bookReposatory.findById(bookid).orElseThrow(()-> 
            new IllegalArgumentException("Wrong book isbn"));
            model.addAttribute("book", book);
            return "editbook";
        }
        @PostMapping("/bookupdate")
        public String bookUpdate(@ModelAttribute Book book){
            bookReposatory.save(book);
            return "redirect:/booklist";
        }
}
