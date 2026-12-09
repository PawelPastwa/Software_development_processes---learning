package com.example.FunctionalTesting.steps;

import org.springframework.stereotype.Component;

import static com.github.tomakehurst.wiremock.client.WireMock.*;

@Component
public class ContactServiceSteps {

    public void expectGetClientContacts(long clientId, String body) {
        stubFor(get(urlPathMatching("/contacts"))
                .withQueryParam("clientId", equalTo(String.valueOf(clientId)))
                .willReturn(okJson(body)));
    }
}