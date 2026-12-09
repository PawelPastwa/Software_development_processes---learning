package com.example.FunctionalTesting.controller;

import com.example.FunctionalTesting.domain.Client;
import com.example.FunctionalTesting.domain.ClientContact;
import com.example.FunctionalTesting.domain.ClientDetails;
import com.example.FunctionalTesting.service.ClientService;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/client")
@AllArgsConstructor
public class ClientController {

    private final ClientService clientService;

    @GetMapping("/{clientId}")
    public Client getClient(@PathVariable long clientId) {
        return clientService.getClient(clientId);
    }

    @PostMapping("/{clientId}/details")
    public void saveClientDetails(@PathVariable long clientId, @RequestBody ClientDetails clientDetails) {
        clientService.saveClientDetails(clientId, clientDetails);
    }

    @GetMapping("/{clientId}/details")
    public ClientDetails getClientDetails(@PathVariable long clientId) {
        return clientService.getClientDetails(clientId);
    }

    @PutMapping("/{clientId}/details")
    public ClientDetails updateClientDetails(@PathVariable long clientId, @RequestBody ClientDetails clientDetails) {
        return clientService.updateClientDetails(clientId, clientDetails);
    }

    @DeleteMapping("/{clientId}/details")
    public void deleteClientDetails(@PathVariable long clientId) {
        clientService.deleteClientDetails(clientId);
    }

    @GetMapping("/{clientId}/contact")
    public ClientContact getClientContact(@PathVariable long clientId) {
        return clientService.getClientContact(clientId);
    }
}