package prova_web_simulado.dto.responses;

import com.fasterxml.jackson.annotation.JsonProperty;

public record RoomResponse(
        Long id,
        @JsonProperty("nome")
        String name,
        @JsonProperty("localizacao")
        String location,
        @JsonProperty("capacidade")
        Integer maximumCapacity,
        @JsonProperty("ativa")
        Boolean isAvailable
) {}
