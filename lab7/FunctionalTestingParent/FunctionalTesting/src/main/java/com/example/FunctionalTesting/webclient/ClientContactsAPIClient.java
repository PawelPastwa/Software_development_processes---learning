package com.example.FunctionalTesting.webclient;

import com.example.FunctionalTesting.domain.ClientContact;
import java.net.URI;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.util.UriComponentsBuilder;

@Component
public class ClientContactsAPIClient {

    private final RestTemplate restTemplate;
    private final String contactsServiceUrl;

    public ClientContactsAPIClient(@Value("${contacts.service.url}") final String contactsServiceUrl) {
        this.contactsServiceUrl = contactsServiceUrl;
        this.restTemplate = new RestTemplate();
    }

    public ClientContact getClientContact(long clientId) {
        URI uri = UriComponentsBuilder.fromUriString(contactsServiceUrl + "/contacts")
                .queryParam("clientId", clientId)
                .build()
                .toUri();
        return restTemplate.getForObject(uri, ClientContact.class);
    }
}