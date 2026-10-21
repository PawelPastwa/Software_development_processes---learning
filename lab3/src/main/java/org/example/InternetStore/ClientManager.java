package org.example.InternetStore;

public class ClientManager {
    public void changeClientData(Client client, String name, String phone) {
        client.setName(name);
        client.setPhone(phone);
    }
}
