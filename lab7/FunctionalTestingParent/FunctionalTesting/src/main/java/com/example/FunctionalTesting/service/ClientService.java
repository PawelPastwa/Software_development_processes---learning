package com.example.FunctionalTesting.service;

import com.example.FunctionalTesting.domain.Client;
import com.example.FunctionalTesting.domain.ClientContact;
import com.example.FunctionalTesting.domain.ClientDetails;
import com.example.FunctionalTesting.domain.ClientDetailsEntity;
import com.example.FunctionalTesting.repository.ClientDetailsRepository;
import com.example.FunctionalTesting.webclient.ClientContactsAPIClient;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

@Service
@AllArgsConstructor
@Transactional
public class ClientService {

    private final ClientDetailsRepository clientDetailsRepository;
    private final ClientContactsAPIClient contactsAPIClient;

    public Client getClient(long clientId) {
        ClientDetailsEntity clientDetailsEntity = findEntityOrThrow(clientId);
        ClientDetails clientDetails = ClientDetails.fromEntity(clientDetailsEntity);
        ClientContact clientContact = contactsAPIClient.getClientContact(clientId);
        return Client.of(clientDetails, clientContact);
    }

    public void saveClientDetails(long clientId, ClientDetails clientDetails) {
        ClientDetailsEntity clientDetailsEntity = clientDetails.toEntity(clientId);
        clientDetailsRepository.save(clientDetailsEntity);
    }

    public ClientDetails getClientDetails(long clientId) {
        ClientDetailsEntity clientDetailsEntity = findEntityOrThrow(clientId);
        return ClientDetails.fromEntity(clientDetailsEntity);
    }

    // Dodatkowa funkcja 1 (Zadanie 7.3 pkt 14): aktualizacja danych klienta
    public ClientDetails updateClientDetails(long clientId, ClientDetails clientDetails) {
        ClientDetailsEntity entity = findEntityOrThrow(clientId);
        entity.setFirstName(clientDetails.getFirstName());
        entity.setLastName(clientDetails.getLastName());
        ClientDetailsEntity saved = clientDetailsRepository.save(entity);
        return ClientDetails.fromEntity(saved);
    }

    // Dodatkowa funkcja 2 (Zadanie 7.3 pkt 14): usunięcie danych klienta
    public void deleteClientDetails(long clientId) {
        ClientDetailsEntity entity = findEntityOrThrow(clientId);
        clientDetailsRepository.delete(entity);
    }

    // Dodatkowa funkcja 3 (Zadanie 7.3 pkt 14): pobranie danych kontaktowych klienta
    public ClientContact getClientContact(long clientId) {
        return contactsAPIClient.getClientContact(clientId);
    }

    private ClientDetailsEntity findEntityOrThrow(long clientId) {
        return clientDetailsRepository.findById(clientId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Client not found: " + clientId));
    }
}