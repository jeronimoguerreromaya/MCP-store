package com.example.store.infrastructure.persistence.client;

import com.example.store.domain.model.Client;
import org.springframework.stereotype.Component;

@Component
public class ClientEntityMapper {

    public Client toDomain(ClientEntity entity) {
        return new Client(entity.getId(), entity.getDocumentNumber());
    }

    public ClientEntity toEntity(Client client) {
        return new ClientEntity(client.getId(), client.getDocumentNumber());
    }
}
