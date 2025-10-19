package com.jeespringmvc.springmvc.web;

import com.jeespringmvc.springmvc.entity.Client;
import com.jeespringmvc.springmvc.repository.ClientRepository;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import javax.naming.Binding;

@Controller
@RequestMapping("/clients")
public class ClientController {

    private final ClientRepository clientRepository;
    private final Logger logger = org.slf4j.LoggerFactory.getLogger(ClientController.class);

    public ClientController(ClientRepository clientRepository) {
        this.clientRepository = clientRepository;
    }

    @GetMapping("/list")   // http://localhost:8080/clients/list?page=0&size=3&keyword=
    public String listClients(Model model,
                              @RequestParam(name = "page", defaultValue = "0") int page,
                              @RequestParam(name = "size", defaultValue = "3") int size,
                              @RequestParam(name = "keyword", defaultValue = "") String keyword) {

        Page<Client> pageClients;


        if (keyword.isEmpty()) {
            pageClients = clientRepository.findAll(PageRequest.of(page, size));
        } else {
            pageClients = clientRepository
                    .findByNomContainsIgnoreCaseOrPrenomContainsIgnoreCase(keyword, keyword, PageRequest.of(page, size));
        }

        model.addAttribute("listeClients", pageClients.getContent());
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPages", pageClients.getTotalPages());
        model.addAttribute("keyword", keyword);
        model.addAttribute("pageTitle", "Liste des Clients");

        return "listeClients";
    }

    @GetMapping("/delete/{id}")
    public String deleteClient(@PathVariable("id") Long reference,
                               @RequestParam(name = "page", defaultValue = "0") int page,
                               @RequestParam(name = "keyword", defaultValue = "") String keyword) {

        clientRepository.deleteById(reference);
        logger.info("Client with reference {} has been deleted.", reference);

        return "redirect:/clients/list?page=" + page + "&keyword=" + keyword;
    }

    @GetMapping("/add")
    public String showAddClientForm(Model model) {
        model.addAttribute("client", new Client());
        return "addClient";
    }

    @PostMapping("/save")
    public String saveClient(@Valid @ModelAttribute("client") Client client,BindingResult result, Model model) {

        if (result.hasErrors()) {
            model.addAttribute("pageTitle", "Ajouter un Client");
            logger.warn("Validation errors while submitting form: {}", result.getAllErrors());
            return "addClient";
        }

        clientRepository.save(client);
        logger.info("New client added: {}", client);
        return "redirect:/clients/list";
    }

    @GetMapping("/edit/{id}")
    public String showEditClientForm(@PathVariable("id") Long reference, Model model) {
        Client client = clientRepository.findById(reference)
                .orElseThrow(() -> new IllegalArgumentException("Invalid client reference: " + reference));
        model.addAttribute("client", client);
        return "editClient";
    }

    @PostMapping("/update")
    public String updateClient(@Valid @ModelAttribute("client") Client client, BindingResult result, Model model) {

        if (result.hasErrors()) {
            model.addAttribute("pageTitle", "Modifier le Client");
            logger.warn("Validation errors while submitting form: {}", result.getAllErrors());
            return "editClient";
        }

        clientRepository.save(client);
        logger.info("Client updated: {}", client);
        return "redirect:/clients/list";
    }
}
