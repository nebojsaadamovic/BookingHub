package com.fortress.BookingHub.dto;


import com.fortress.BookingHub.entity.Role;

// DTO za registraciju
public class RegisterRequest {
    String email;
    String password;
    Role role;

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

    public Role getRole() {
        return role;
    }

    public void setRoleName(Role role) {
        this.role = role;
    }
}
