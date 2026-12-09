package users;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.example.users.User;
import org.junit.jupiter.api.Test;

class UserTest {
    @Test
    void groupedAssertionsUser() {
        User user = new User("Paweł", "Kowalski");
        assertAll("User name verification",
                () -> assertTrue(user.getFirstName().equals("Paweł") || user.getLastName().equals("Paweł"),
                        "First name or last name should be Paweł")
        );
    }
}