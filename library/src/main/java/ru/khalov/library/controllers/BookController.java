package ru.khalov.library.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import ru.khalov.library.models.Book;
import ru.khalov.library.models.Client;
import ru.khalov.library.services.BookService;
import ru.khalov.library.services.ClientService;

import java.util.List;

@Controller
@RequestMapping("/book")
public class BookController {
    private final BookService bookService;
    private final ClientService clientService;

    @Autowired
    public BookController(BookService bookService, ClientService clientService){
        this.bookService = bookService;
        this.clientService = clientService;
    }

    @GetMapping()
    public String getAllBooks(Model model, @RequestParam(value = "page", required = false) Integer page,
                             @RequestParam(value = "items_per_page", required = false) Integer itemsPerPage,
                             @RequestParam(value = "sort_by_year", required = false) boolean sortByYear){

        if(page != null && itemsPerPage != null && page > 0 && itemsPerPage > 0){
            model.addAttribute("books", bookService.paginationBook(page, itemsPerPage));
        } else if(sortByYear) {
            model.addAttribute("books", bookService.sortBookByYear());
        } else {
            model.addAttribute("books", bookService.findAll());
        }
        return "book/getAllBooks";
    }

    @GetMapping("/{id}")
    public String getBookById(Model model, @PathVariable("id") int id){
        model.addAttribute("book", bookService.findOne(id));
        Client owner = bookService.getBookOwner(id);

        if(owner != null) {
           model.addAttribute("owner", owner);
        } else {
            model.addAttribute("clients", clientService.findAll());
        }

        return "book/getBookById";
    }

    @GetMapping("/new")
    public String crateBook(Model model){
        model.addAttribute("book", new Book());
        return "book/addNewBook";
    }

    @PostMapping()
    public String addNewBook(@ModelAttribute("book")Book book, BindingResult bindingResult, Model model){
        if(bindingResult.hasErrors()) return "redirect:book/addNewBook";

        bookService.add(book);
        return "redirect:/book";
    }

    @PatchMapping("/{id}")
    public String updateBook(@ModelAttribute("book") Book book, @PathVariable("id") int id){
        bookService.update(id, book);
        return "redirect:/book/" + id;
    }

    @DeleteMapping("/{id}")
    public String delete(@PathVariable("id") int id){
        bookService.delete(id);
        return "redirect:/book";
    }

    //// назначает кНИГУ ////
    @PatchMapping("/{id}/assign")
    public String assign(@PathVariable("id") int id, @RequestParam("clientId") int clientId){
        bookService.assign(id, clientId);
        return "redirect:/book/" + id;
    }

    //// освобождает кНИГУ ////
    @PatchMapping("/{id}/release")
    public String release(@PathVariable("id")int id) {
        bookService.release(id);
        return "redirect:/book/" + id;
    }

    @GetMapping("/search")
    public String search() {
        return "book/search";
    }

    @PostMapping("/search")
    public String findByTitle(@RequestParam("str") String str, Model model){
        List<Book> books = bookService.findBookByTitleStartingWith(str);
        if(books == null) return "redirect:/book/search";
        model.addAttribute("books", books);
        return "book/getAllBooks";
    }

}
