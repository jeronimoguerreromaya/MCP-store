package com.example.store.infrastructure.persistence.supplier;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "supplier")
public class SupplierEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "tax_id", nullable = false, unique = true)
    private String taxId;

    @Column(name = "name", nullable = false)
    private String name;

    @Column(name = "contact")
    private String contact;

    protected SupplierEntity() {
    }

    public SupplierEntity(Long id) {
        this.id = id;
    }

    public SupplierEntity(Long id, String taxId, String name, String contact) {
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
}
