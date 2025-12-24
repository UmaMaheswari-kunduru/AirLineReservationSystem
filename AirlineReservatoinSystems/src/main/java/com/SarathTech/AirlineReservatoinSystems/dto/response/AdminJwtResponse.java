package com.SarathTech.AirlineReservatoinSystems.dto.response;

import java.util.List;

public class AdminJwtResponse {
    private String token;
    private String type = "Bearer";
    private Long adminId;
    private String username;
    private String email;
    private String fullName;
    private List<String> roles;

    public AdminJwtResponse(String accessToken, Long adminId, String username, String email, String fullName, List<String> roles) {
        this.token = accessToken;
        this.adminId = adminId;
        this.username = username;
        this.email = email;
        this.fullName = fullName;
        this.roles = roles;
    }

    public String getAccessToken() {
        return token;
    }

    public void setAccessToken(String accessToken) {
        this.token = accessToken;
    }

    public String getTokenType() {
        return type;
    }

    public void setTokenType(String tokenType) {
        this.type = tokenType;
    }

    public Long getAdminId() {
        return adminId;
    }

    public void setAdminId(Long adminId) {
        this.adminId = adminId;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public List<String> getRoles() {
        return roles;
    }
}
