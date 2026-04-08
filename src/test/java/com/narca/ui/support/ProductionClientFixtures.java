package com.narca.ui.support;

import com.narca.ui.model.ClientData;
import java.util.Arrays;
import java.util.stream.Stream;
import org.junit.jupiter.params.provider.Arguments;

public final class ProductionClientFixtures {
    private ProductionClientFixtures() {
    }

    public static Stream<Arguments> clients() {
        return Stream.of(
            // PERSONAS NATURALES (cédula)
            client("1103338776", "ALVAREZ AULESTIA GONZALO BOLIVAR", "0962345678", "gonzalo.alvarez@outlook.com"),
            client("0701863979", "GONZALEZ MACAS PATRICIA MARIA", "0936677889", "patricia.gonzalez@hotmail.com"),
    
            // EMPRESAS PRIVADAS (RUC)
            client("1790425282001", "DURALLANTA S.A.", "0972233445", "ventas@durallanta.com"),
            client("2390624002001", "IMPORCADIIMPORTACIONES SA", "0990001112", "info@imporcadi.com"),
    
            // ENTIDADES PUBLICAS / MUNICIPIOS
            client("1191700445001", "LIGA DEPORTIVA CANTONAL DE CALVAS", "0945050505", "liga.calvas@gmail.com"),
            client("1191794482001", "CLIPP ECUADOR S.A.S", "0917890123", "contacto@clipp.com")
        );
    }

    private static Arguments client(String identification, String fullName, String phone, String email) {
        NameParts nameParts = splitName(fullName);
        return Arguments.of(
                identification,
                fullName,
                new ClientData(
                        nameParts.firstName(),
                        nameParts.lastName(),
                        identification,
                        phone,
                        email,
                        ""));
    }

    private static NameParts splitName(String fullName) {
        String normalized = sanitizeName(fullName);
        String[] tokens = normalized.split(" ");

        if (tokens.length <= 1) {
            return new NameParts(normalized, normalized);
        }

        if (tokens.length == 2) {
            return new NameParts(tokens[0], tokens[1]);
        }

        int middle = (int) Math.ceil(tokens.length / 2.0);
        String firstName = String.join(" ", Arrays.copyOfRange(tokens, 0, middle));
        String lastName = String.join(" ", Arrays.copyOfRange(tokens, middle, tokens.length));
        return new NameParts(firstName, lastName);
    }

    private static String sanitizeName(String fullName) {
        if (fullName == null) {
            return "";
        }

        return fullName
                .replaceAll("[^A-Za-zÁÉÍÓÚáéíóúÑñ\\s]", " ")
                .trim()
                .replaceAll("\\s+", " ");
    }

    private record NameParts(String firstName, String lastName) {
    }
}
