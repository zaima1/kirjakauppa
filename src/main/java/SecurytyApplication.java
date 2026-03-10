import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;

import hh.sof.bookstore.domain.AppUserRepository;
import hh.sof.bookstore.domain.Appuser;
import hh.sof.bookstore.domain.Book;
import hh.sof.bookstore.domain.BookReposatory;
import hh.sof.bookstore.domain.CategoryRepository;
import hh.sof.bookstore.domain.Category;

public class SecurytyApplication {
private static final Logger log = LoggerFactory.getLogger(SecurytyApplication.class);

	public static void main(String[] args) {
		SpringApplication.run(SecurytyApplication.class, args);
	}
		
	@Bean
	public CommandLineRunner bookstoreSecurity(BookReposatory bookReposatory, 
		CategoryRepository categoryRepository, AppUserRepository appUserRepository) {
		return (args) -> {
			log.info("save a couple of students");
           Category romance = categoryRepository.save(new Category((long) 1234, "romance"));
			Category scifi = categoryRepository.save(new Category((long)5678, "scifi"));

			bookReposatory.save(new Book("Java", "Annika", 1970, (long) 12345, 22.90, romance));
			bookReposatory.save(new Book("python", "Alisa", 1990, (long) 8976,26.90, scifi));
			// Create users: admin/admin user/user
			Appuser user1 = new Appuser("Alisa", "$2a$06$3jYRJrg0ghaaypjZ/.g4SethoeA51ph3UD4kZi9oPkeMTpjKU5uo6", "USER", "alisa.s@gmail.com");
			Appuser user2 = new Appuser("Kalle", "$2a$10$0MMwY.IQqpsVc1jC8u7IJ.2rT8b0Cd3b3sfIBGV2zfgnPGtT4r0.C", "ADMIN", "kalle.kalle@gmail.com");

			appUserRepository.save(user1);
			appUserRepository.save(user2);
	
			
			log.info("fetch all books");
			for (Book book : bookReposatory.findAll()) {
				log.info(book.toString());
			}
		};
	}
}