package com.example.FunctionalTesting.domain;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Value;

@Value
public class ClientDetails {
    String firstName;
    String lastName;

    @JsonCreator
    public static ClientDetails of(
            @JsonProperty("firstName") String firstName,
            @JsonProperty("lastName") String lastName) {
        return new ClientDetails(firstName, lastName);
    }

    public static ClientDetails fromEntity(ClientDetailsEntity entity) {
        return ClientDetails.of(entity.getFirstName(), entity.getLastName());
    }

    public ClientDetailsEntity toEntity(long userId) {
        return new ClientDetailsEntity(userId, firstName, lastName);
    }
}