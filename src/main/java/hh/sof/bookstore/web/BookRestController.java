package hh.sof.bookstore.web;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import hh.sof.bookstore.domain.Book;
import hh.sof.bookstore.domain.BookReposatory;



@CrossOrigin
@Controller
@RequestMapping("/api")
public class BookRestController {

    private BookReposatory bookReposatory;

    public BookRestController(BookReposatory bookReposatory){
        this.bookReposatory= bookReposatory;
    }

    @GetMapping("/book")
    public @ResponseBody List <Book> bookRest(){
        return (List <Book>) bookReposatory.findAll();
    }
    
    @GetMapping("/book/{id}")
    public @ResponseBody Optional <Book> findBook(@PathVariable("id") Long idl){
        return bookReposatory.findById(idl);
    }

     @PostMapping("/book")  
    public @ResponseBody Book saveBook(@RequestBody Book book) {	
    	return bookReposatory.save(book);
    }

}
