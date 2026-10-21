package org.example.UserService;

public class User {
    protected String userName;
    protected String login;
    protected String pwdHash;
    protected UserService service;
    protected boolean loggedIn = false;

    public User(String userName, String login, String pwd) {
        this.userName = userName;
        this.login = login;
        this.pwdHash = generateHash(pwd);
    }

    protected String generateHash(String pwd) {
        return SHA256.hash(pwd);
    }

    public void logIn(String pwd) {
        if (this.pwdHash.equals(generateHash(pwd))) {
            service.logIn(userName, pwdHash);
            this.loggedIn = true;
        }
    }

    public void logOut() {
        service.logOut(userName);
        this.loggedIn = false;
    }
}
