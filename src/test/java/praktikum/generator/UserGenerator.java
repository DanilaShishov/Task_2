package praktikum.generator;

import praktikum.model.User;

import java.util.UUID;

public final class UserGenerator {

    private UserGenerator() {
    }

    public static User uniqueUser() {
        String id = UUID.randomUUID()
                .toString()
                .replace("-", "");

        return new User(
                "qa-" + id + "@example.com",
                "Password123!",
                "User-" + id.substring(0, 10)
        );
    }

    public static String uniqueEmail() {
        String id = UUID.randomUUID()
                .toString()
                .replace("-", "");

        return "updated-" + id + "@example.com";
    }

    public static String uniqueName() {
        String id = UUID.randomUUID()
                .toString()
                .replace("-", "");

        return "Updated-" + id.substring(0, 10);
    }
}