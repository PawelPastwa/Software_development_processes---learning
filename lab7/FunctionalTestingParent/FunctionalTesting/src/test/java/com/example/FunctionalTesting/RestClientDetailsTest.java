package com.example.FunctionalTesting;

import org.junit.jupiter.api.Test;
import org.skyscreamer.jsonassert.JSONAssert;

public class RestClientDetailsTest extends BaseFunctionalTest {

    private static final long CLIENT_ID = 123456L;
    private static final long DELETE_CLIENT_ID = 654321L;

    private final String clientContactsResponse = readFile("json/client_contacts.json");
    private final String clientDetails = readFile("json/client_details.json");
    private final String updatedClientDetails = readFile("json/client_details_updated.json");
    private final String expectedClientResponse = readFile("json/client.json");

    @Test
    public void shouldSaveAndRetrieveClientDetails() throws Exception {
        // when
        clientDetailsServiceSteps.saveClientDetails(CLIENT_ID, clientDetails);

        // then
        String actualClientDetails = clientDetailsServiceSteps.getClientDetails(CLIENT_ID);

        // expect
        JSONAssert.assertEquals(clientDetails, actualClientDetails, false);
    }

    @Test
    public void shouldSaveClientDetailsAndRetrieveUser() throws Exception {
        // when
        clientDetailsServiceSteps.saveClientDetails(CLIENT_ID, clientDetails);
        // and
        contactsServiceSteps.expectGetClientContacts(CLIENT_ID, clientContactsResponse);

        // then
        String actualClientResponse = clientDetailsServiceSteps.getClient(CLIENT_ID);

        // expect
        JSONAssert.assertEquals(expectedClientResponse, actualClientResponse, false);
    }

    // Testy dla 3 dodatkowych funkcji (Zadanie 7.3 pkt 14):

    @Test
    public void shouldUpdateClientDetails() throws Exception {
        // when
        clientDetailsServiceSteps.saveClientDetails(CLIENT_ID, clientDetails);

        // then
        String actualUpdatedDetails = clientDetailsServiceSteps.updateClientDetails(CLIENT_ID, updatedClientDetails);

        // expect
        JSONAssert.assertEquals(updatedClientDetails, actualUpdatedDetails, false);
    }

    @Test
    public void shouldDeleteClientDetails() {
        // when
        clientDetailsServiceSteps.saveClientDetails(DELETE_CLIENT_ID, clientDetails);

        // then
        clientDetailsServiceSteps.deleteClientDetails(DELETE_CLIENT_ID);

        // expect
        clientDetailsServiceSteps.expectClientDetailsNotFound(DELETE_CLIENT_ID);
    }

    @Test
    public void shouldRetrieveClientContactOnly() throws Exception {
        // when
        contactsServiceSteps.expectGetClientContacts(CLIENT_ID, clientContactsResponse);

        // then
        String actualContacts = clientDetailsServiceSteps.getClientContact(CLIENT_ID);

        // expect
        JSONAssert.assertEquals(clientContactsResponse, actualContacts, false);
    }
}