package com.example.store.domain.model;

import java.util.Objects;

public class Supplier {

    private final Long id;
    private final String taxId;
    private final String name;
    private final String contact;

    public Supplier(Long id, String taxId, String name, String contact) {
        this.id = id;
        this.taxId = taxId;
        this.name = name;
        this.contact = contact;
    }

    public Long getId() {
        return id;
    }

    public String getTaxId() {
        return taxId;
    }

    public String getName() {
        return name;
    }

    public String getContact() {
        return contact;
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Supplier supplier)) {
            return false;
        }
        return Objects.equals(id, supplier.id)
                && Objects.equals(taxId, supplier.taxId)
                && Objects.equals(name, supplier.name)
                && Objects.equals(contact, supplier.contact);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, taxId, name, contact);
    }

    @Override
    public String toString() {
        return "Supplier{id=" + id + ", taxId='" + taxId + "', name='" + name + "'}";
    }
}
