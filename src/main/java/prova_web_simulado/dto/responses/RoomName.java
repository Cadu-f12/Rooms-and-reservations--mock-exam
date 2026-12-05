package prova_web_simulado.dto.responses;

import com.fasterxml.jackson.annotation.JsonProperty;

public record RoomName(
        Long id,
        @JsonProperty("nome")
        String name,
        @JsonProperty("localizacao")
        String location
) {
}
