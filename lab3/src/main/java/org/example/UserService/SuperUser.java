package org.example.UserService;

public class SuperUser extends User {
    private double age;
    private double[] permissions;

    public SuperUser(String userName, String login, String pwd) {
        super(userName, login, pwd);
    }

    @Override
    protected String generateHash(String pwd) {
        return SHA512.hash(pwd);
    }

    public void setPermissions(double[] perms) {
        this.permissions = perms;
    }

    public double[] getPermissions() {
        return this.permissions;
    }
}
