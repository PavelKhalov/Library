package ru.khalov.library.services;

import org.springframework.beans.factory.annotation.Autowired;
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
public class ClientService {
    private final ClientRepository clientRepository;
    private final BookRepository bookRepository;

    @Autowired
    public ClientService(ClientRepository clientRepository, BookRepository bookRepository){
        this.clientRepository = clientRepository;
        this.bookRepository = bookRepository;
    }

    public List<Client> findAll() {return clientRepository.findAll();}

    public Client findOne(int id){
        Optional<Client> client = clientRepository.findById(id);
        return client.orElse(null);
    }

    @Transactional
    public void add(Client client) {clientRepository.save(client);}

    @Transactional
    public void update(int id, Client clientUpdate){
        clientUpdate.setId(id);
        clientRepository.save(clientUpdate);
    }

    @Transactional
    public void delete(int id){
        clientRepository.deleteById(id);
    }

    public List<Book> getAllBooksClient(int id) {
        return bookRepository.findAllByOwnerId(id);
    }

    public Client getClientByFio(String fio){
        return clientRepository.findClientByFio(fio).orElse(null);
    }

}
