package com.example.doctorscarespringbootapplication.dto;

import com.example.doctorscarespringbootapplication.entity.User;

public class AuthUserResponse {

    private int id;
    private String name;
    private String email;
    /** Lowercase app role: patient | doctor | admin */
    private String type;

    public static AuthUserResponse fromUser(User user) {
        AuthUserResponse r = new AuthUserResponse();
        r.id = user.getId();
        r.name = user.getName();
        r.email = user.getEmail();
        String role = user.getRole() == null ? "" : user.getRole();
        r.type = role.replaceFirst("(?i)^ROLE_", "").toLowerCase();
        return r;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public String getType() {
        return type;
    }
}
