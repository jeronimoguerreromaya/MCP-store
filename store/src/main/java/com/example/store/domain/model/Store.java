package com.example.store.domain.model;

import java.util.Objects;

public class Store {

    private final Long id;
    private final String name;
    private final String city;
    private final String address;
    private final String phone;
    private final String email;

    public Store(Long id, String name, String city, String address, String phone, String email) {
        this.id = id;
        this.name = name;
        this.city = city;
        this.address = address;
        this.phone = phone;
        this.email = email;
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getCity() {
        return city;
    }

    public String getAddress() {
        return address;
    }

    public String getPhone() {
        return phone;
    }

    public String getEmail() {
        return email;
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Store store)) {
            return false;
        }
        return Objects.equals(id, store.id)
                && Objects.equals(name, store.name)
                && Objects.equals(city, store.city)
                && Objects.equals(address, store.address)
                && Objects.equals(phone, store.phone)
                && Objects.equals(email, store.email);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, name, city, address, phone, email);
    }

    @Override
    public String toString() {
        return "Store{id=" + id + ", name='" + name + "', city='" + city + "'}";
    }
}
