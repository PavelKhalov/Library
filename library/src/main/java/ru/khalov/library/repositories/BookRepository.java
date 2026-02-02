package ru.khalov.library.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import ru.khalov.library.models.Book;

import java.util.List;


@Repository
public interface BookRepository extends JpaRepository<Book, Integer> {
    Book findBookByTitle(String title);

    List<Book> findAllByOwnerId(int ownerId);

    List<Book> findBookByTitleStartingWithIgnoreCase(String title);
}
