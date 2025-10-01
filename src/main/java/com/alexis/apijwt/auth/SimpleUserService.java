package com.alexis.apijwt.auth;

import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
public class SimpleUserService {

    // usuario:password - en la vida real usa BD + passwords con bcrypt
    private final Map<String, String> users = new HashMap<>();

    public SimpleUserService() {
        users.put("user", "pass");      // ejemplo
        users.put("admin", "admin123");
    }

    public boolean checkCredentials(String username, String password) {
        return users.containsKey(username) && users.get(username).equals(password);
    }
}