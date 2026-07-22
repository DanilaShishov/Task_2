package praktikum.model;

import java.util.LinkedHashMap;
import java.util.Map;

public class User {

    private final String email;
    private final String password;
    private final String name;

    public User(
            String email,
            String password,
            String name
    ) {
        this.email = email;
        this.password = password;
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public String getPassword() {
        return password;
    }

    public String getName() {
        return name;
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

        if (name != null) {
            body.put("name", name);
        }

        return body;
    }
}