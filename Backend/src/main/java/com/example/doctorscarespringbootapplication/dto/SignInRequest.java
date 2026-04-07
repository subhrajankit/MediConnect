package com.example.doctorscarespringbootapplication.dto;

import jakarta.validation.constraints.NotBlank;

public class SignInRequest {

    @NotBlank
    private String email;

    @NotBlank
    private String password;

    /** One of: patient, doctor, admin (must match the account role). */
    @NotBlank
    private String role;

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }
}
