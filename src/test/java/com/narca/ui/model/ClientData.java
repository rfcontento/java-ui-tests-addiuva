package com.narca.ui.model;

public record ClientData(
        String firstName,
        String lastName,
        String identification,
        String phone,
        String email,
        String address) {
}
