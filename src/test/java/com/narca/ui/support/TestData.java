package com.narca.ui.support;

import com.narca.ui.model.ClientData;
import java.time.Instant;

public final class TestData {
    private TestData() {
    }

    public static ClientData validClient() {
        long suffix = Instant.now().toEpochMilli();
        return new ClientData(
                "Juan",
                "Perez",
                validCedula("171234567"),
                "+593 987 654 321",
                "qa+" + suffix + "@example.com",
                "Av. Principal 123 y Secundaria");
    }

    public static String validCedula(String firstNineDigits) {
        if (firstNineDigits == null || !firstNineDigits.matches("\\d{9}")) {
            throw new IllegalArgumentException("Se requieren 9 digitos para construir una cedula valida.");
        }

        int[] coefficients = {2, 1, 2, 1, 2, 1, 2, 1, 2};
        int total = 0;
        for (int i = 0; i < firstNineDigits.length(); i++) {
            int digit = Character.getNumericValue(firstNineDigits.charAt(i));
            int product = digit * coefficients[i];
            if (product >= 10) {
                product -= 9;
            }
            total += product;
        }

        int verifier = total % 10 == 0 ? 0 : 10 - (total % 10);
        return firstNineDigits + verifier;
    }

    public static String invalidCedula() {
        String valid = validCedula("171234567");
        int lastDigit = Character.getNumericValue(valid.charAt(valid.length() - 1));
        int invalidLastDigit = (lastDigit + 1) % 10;
        return valid.substring(0, valid.length() - 1) + invalidLastDigit;
    }

    public static String validNaturalRuc() {
        return validCedula("171234567") + "001";
    }

    public static String invalidRuc() {
        return validCedula("171234567") + "000";
    }
}
