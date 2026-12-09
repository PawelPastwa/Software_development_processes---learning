package com.example.FunctionalTesting.steps;

import static com.github.tomakehurst.wiremock.client.WireMock.equalTo;
import static com.github.tomakehurst.wiremock.client.WireMock.get;
import static com.github.tomakehurst.wiremock.client.WireMock.okJson;
import static com.github.tomakehurst.wiremock.client.WireMock.stubFor;
import static com.github.tomakehurst.wiremock.client.WireMock.urlPathMatching;

import org.springframework.stereotype.Component;

@Component
public class ContactServiceSteps {

    public void expectGetClientContacts(long clientId, String body) {
        stubFor(get(urlPathMatching("/contacts"))
                .withQueryParam("clientId", equalTo(String.valueOf(clientId)))
                .willReturn(okJson(body)));
    }
}