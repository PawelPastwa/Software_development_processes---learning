package org.example.UserService;

public class Admin extends User {
    private double age;
    private double[] permissions;

    public Admin(String userName, String login, String pwd) {
        super(userName, "Admin" + login, pwd);
    }

    @Override
    protected String generateHash(String pwd) {
        return SHA1.hash(pwd);
    }

    public void setPermissions(double[] perms) {
        System.out.println("Set permissions");
        this.permissions = perms;
    }

    public double[] getPermissions() {
        return this.permissions;
    }

    public double getPermission(int index) {
        return this.permissions[index];
    }
}
