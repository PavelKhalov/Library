package ru.khalov.library.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.khalov.library.models.Book;
import ru.khalov.library.models.Client;
import ru.khalov.library.repositories.BookRepository;
import ru.khalov.library.repositories.ClientRepository;

import java.util.List;
import java.util.Optional;

@Service
@Transactional(readOnly = true)
public class BookService {
    private final BookRepository bookRepository;
    private final ClientRepository clientRepository;

    @Autowired
    public BookService(BookRepository bookRepository, ClientRepository clientRepository) {
        this.bookRepository = bookRepository;
        this.clientRepository = clientRepository;
    }

    public List<Book> findAll(){
        return bookRepository.findAll();
    }

    public Book findOne(int id){
        Optional<Book> book = bookRepository.findById(id);
        return book.orElse(null);
    }

    @Transactional
    public void add (Book book){bookRepository.save(book);}

    @Transactional
    public void update(int id, Book bookUpdate){
        bookUpdate.setId(id);
        bookRepository.save(bookUpdate);
    }

    @Transactional
    public void delete(int id) {
        bookRepository.deleteById(id);
    }

    public Client getBookOwner(int id) {
        Optional<Book> book = bookRepository.findById(id);
        return book.orElseThrow().getOwner();
    }

    @Transactional
    public void assign(int id, int clientId){
        Book book = bookRepository.findById(id).get();
        book.setOwner(clientRepository.getClientById(clientId));
        bookRepository.save(book);
    }

    @Transactional
    public void release(int id){
        Optional<Book> book = bookRepository.findById(id);
        book.orElseThrow().setOwner(null);
        bookRepository.save(book.orElse(null));
    }

    public Book getBookByTitle(String title) {return bookRepository.findBookByTitle(title);}

    public List<Book> paginationBook(int page, int itemsPerPage) {
        return bookRepository.findAll(PageRequest.of(page, itemsPerPage)).getContent();
    }

    public List<Book> sortBookByYear() {
        return bookRepository.findAll(Sort.by("year"));
    }

    public List<Book> findBookByTitleStartingWith(String str){
        return bookRepository.findBookByTitleStartingWithIgnoreCase(str);
    }
}
