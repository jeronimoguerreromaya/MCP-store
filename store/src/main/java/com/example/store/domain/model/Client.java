package com.example.store.domain.model;

import java.util.Objects;

public class Client {

    private final Long id;
    private final String documentNumber;

    public Client(Long id, String documentNumber) {
        this.id = id;
        this.documentNumber = documentNumber;
    }

    public Long getId() {
        return id;
    }

    public String getDocumentNumber() {
        return documentNumber;
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Client client)) {
            return false;
        }
        return Objects.equals(id, client.id)
                && Objects.equals(documentNumber, client.documentNumber);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, documentNumber);
    }

    @Override
    public String toString() {
        return "Client{id=" + id + ", documentNumber='" + documentNumber + "'}";
    }
}
