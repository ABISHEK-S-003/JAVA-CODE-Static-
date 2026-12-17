class User {
    String username;
    String password;
    int attempts = 0;
    boolean locked = false;

    static int maxAttempts;

    static {
        maxAttempts = 3;
        System.out.println("Security Policy Loaded");
    }

    User(String username, String password) {
        this.username = username;
        this.password = password;
    }

    void login(String input) {
        if (!isEligible(attempts, locked)) {
            System.out.println(username + " Account Locked");
            return;
        }

        if (password.equals(input)) {
            System.out.println(username + " Login Successful");
            attempts = 0;
        } else {
            attempts++;
            System.out.println(username + " Incorrect Password");

            if (attempts >= maxAttempts) {
                locked = true;
                System.out.println(username + " Account Locked");
            }
        }
    }

    static boolean isEligible(int attempts, boolean locked) {
        return attempts < maxAttempts && !locked;
    }
}

public class static9 {
    public static void main(String[] args) {
        User u1 = new User("Arun", "123");
        User u2 = new User("Kumar", "456");
        User u3 = new User("Rahul", "789");

        u1.login("123");

        u2.login("111");
        u2.login("222");
        u2.login("333");

        u3.login("789");
    }
}