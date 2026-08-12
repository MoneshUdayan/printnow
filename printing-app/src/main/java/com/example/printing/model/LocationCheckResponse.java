package com.example.printing.model;

public class LocationCheckResponse {
    public static boolean allowed;

    public LocationCheckResponse() {}

    public LocationCheckResponse(boolean allowed) {
        this.allowed = allowed;
    }

    public boolean isAllowed() {
        return allowed;
    }

    public void setAllowed(boolean allowed) {
        this.allowed = allowed;
    }
}
