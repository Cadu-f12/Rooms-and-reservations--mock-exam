package prova_web_simulado.dto.responses;

import com.fasterxml.jackson.annotation.JsonProperty;
import prova_web_simulado.entities.ReserveStatus;

public record CancelledReserve(
        Long id,
        @JsonProperty("responsavel")
        String responsible,
        ReserveStatus status
) {
}
