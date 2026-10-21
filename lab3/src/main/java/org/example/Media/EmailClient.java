package org.example.Media;
import java.io.File;

public interface EmailClient {
    void attachFileToEmail(File f); // Poprawiono literówkę z "Enmail"
    void sendEmail(Message m);
    Message[] readEmails(String server, String login, String pwd);
}
