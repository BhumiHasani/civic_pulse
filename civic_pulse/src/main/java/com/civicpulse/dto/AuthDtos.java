package com.civicpulse.dto;

import com.civicpulse.model.Role;

public class AuthDtos {

    // -------------------- REGISTER REQUEST --------------------
    public static class RegisterRequest {
        private String name;
        private String email;
        private String password;
        private Role role;

        public RegisterRequest() {}

        public String getName() {
            return name;
        }
        public void setName(String name) {
            this.name = name;
        }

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
        public void setRole(Role role) {
            this.role = role;
        }
    }

    // -------------------- LOGIN REQUEST --------------------
    public static class LoginRequest {
        private String email;
        private String password;

        public LoginRequest() {}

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
    }
}
