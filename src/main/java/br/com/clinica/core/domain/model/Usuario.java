package br.com.clinica.core.domain.model;

import java.util.UUID;

public class Usuario {

    private final UUID id;
    private final String cognitoSub;
    private final String email;

    public Usuario(UUID id, String cognitoSub, String email) {
        this.id = id;
        this.cognitoSub = cognitoSub;
        this.email = email;
    }

    public UUID getId() {
        return id;
    }

    public String getCognitoSub() {
        return cognitoSub;
    }

    public String getEmail() {
        return email;
    }
}
