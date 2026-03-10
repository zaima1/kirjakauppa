package hh.sof.bookstore.domain;

import java.util.List;

import org.springframework.data.repository.CrudRepository;

public interface AppUserRepository extends CrudRepository <Appuser, Long> {

    Appuser findAllByUsername(String username);
}
