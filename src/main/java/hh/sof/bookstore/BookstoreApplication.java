package hh.sof.bookstore;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import hh.sof.bookstore.domain.Book;
import hh.sof.bookstore.domain.BookReposatory;
import hh.sof.bookstore.domain.Category;
import hh.sof.bookstore.domain.CategoryRepository;

@SpringBootApplication
public class BookstoreApplication {

    public static void main(String[] args) {
        SpringApplication.run(BookstoreApplication.class, args);
    }

    @Bean
    public CommandLineRunner createDemoRows(BookReposatory bookRepository, CategoryRepository categoryRepository){

        return (args) ->{
            Category romance = categoryRepository.save(new Category((long)1234, "Romance"));
            Category scifi = categoryRepository.save(new Category((long)5678, "scifi"));
            bookRepository.save(new Book("Java", "Annika", 1970, (long) 12345, 22.90, romance));
            bookRepository.save(new Book("python", "Alisa", 1990, (long) 8976,26.90, scifi));
			

        };
    }
      @Bean
    public CommandLineRunner createDemoCategory(CategoryRepository categoryRepository){

        return (args) ->{
            categoryRepository.save(new Category((long) 1234,"scifi"));
			categoryRepository.save(new Category((long)5678, "romance"));

        };
    }

}
