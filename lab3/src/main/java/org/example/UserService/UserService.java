package org.example.UserService;

public interface UserService {
    void logIn(String username, String pwdHash);
    void logOut(String username);
}
