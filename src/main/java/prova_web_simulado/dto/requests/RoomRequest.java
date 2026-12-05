package prova_web_simulado.dto.requests;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public record RoomRequest(
        @NotNull
        @JsonProperty("nome")
        String name,
        @NotNull
        @JsonProperty("localizacao")
        String location,
        @NotNull
        @Positive
        @JsonProperty("capacidade")
        Integer maximumCapacity,
        @NotNull
        @JsonProperty("ativa")
        Boolean isAvailable
) {}
