package hh.sof.bookstore.domain;

import org.springframework.data.repository.CrudRepository;

public interface BookReposatory extends CrudRepository <Book, Long> {
    }

