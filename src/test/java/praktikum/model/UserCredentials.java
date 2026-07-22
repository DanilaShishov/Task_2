package praktikum.model;

import java.util.LinkedHashMap;
import java.util.Map;

public class UserCredentials {

    private final String email;
    private final String password;

    public UserCredentials(
            String email,
            String password
    ) {
        this.email = email;
        this.password = password;
    }

    public static UserCredentials from(User user) {
        return new UserCredentials(
                user.getEmail(),
                user.getPassword()
        );
    }

    public Map<String, Object> toMap() {
        Map<String, Object> body =
                new LinkedHashMap<>();

        if (email != null) {
            body.put("email", email);
        }

        if (password != null) {
            body.put("password", password);
        }

        return body;
    }
}