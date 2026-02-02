package ru.khalov.library.controllers;

import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import ru.khalov.library.models.Client;
import ru.khalov.library.services.ClientService;
import ru.khalov.library.utils.ClientValidator;

@Controller
@RequestMapping("/client")
public class ClientController {
    private final ClientService clientService;
    private final ClientValidator clientValidator;

    @Autowired
    public ClientController(ClientService clientService, ClientValidator clientValidator){
        this.clientService = clientService;
        this.clientValidator =  clientValidator;
    }

    @GetMapping()
    public String getAllClients(Model model){
        model.addAttribute("clients", clientService.findAll());
        return "client/getAllClients";
    }

    @GetMapping("/{id}")
    public String getClientById(Model model, @PathVariable("id") int id){
        model.addAttribute("client", clientService.findOne(id));
        model.addAttribute("books", clientService.getAllBooksClient(id));
        return "client/getClientById";
    }

    @GetMapping("/new")
    public String createNewClient(Model model){
        model.addAttribute("client", new Client());
        return "client/addNewClient";
    }

    @PostMapping()
    public String addNewClient(@ModelAttribute("client") Client client, BindingResult bindingResult){
        clientValidator.validate(client, bindingResult);

        if(bindingResult.hasErrors()) return "redirect:/client/new";

        clientService.add(client);
        return "redirect:/client";
    }

    @GetMapping("/{id}/edit")
    public String editClient(@PathVariable("id") int id, Model model){
        model.addAttribute("client", clientService.findOne(id));
        return "client/editClient";
    }


    @PatchMapping("/{id}")
    public String updateClient(@ModelAttribute("client") @Valid Client client, BindingResult bindingResult,
                               @PathVariable("id") int id){

        //clientValidator.validate(client, bindingResult);

        if(bindingResult.hasErrors()) return "client/editClient";

        clientService.update(id, client);
        return "redirect:/client/" + id;
    }

    @DeleteMapping("/{id}/delete")
    public String deleteClient(@PathVariable("id") int id) {
        clientService.delete(id);
        return "redirect:/client";
    }


}
