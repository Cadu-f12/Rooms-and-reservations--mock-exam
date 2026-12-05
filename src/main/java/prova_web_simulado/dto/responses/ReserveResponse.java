package prova_web_simulado.dto.responses;

import com.fasterxml.jackson.annotation.JsonProperty;
import prova_web_simulado.entities.ReserveStatus;
import prova_web_simulado.entities.Room;

import java.time.LocalDateTime;

public record ReserveResponse(
        Long id,
        @JsonProperty("responsavel")
        String responsible,
        @JsonProperty("email_responsavel")
        String email,
        @JsonProperty("quantidade_participantes")
        Integer participantsQuantity,
        @JsonProperty("data_hora_inicio")
        LocalDateTime startTime,
        @JsonProperty("data_hora_fim")
        LocalDateTime endTime,
        @JsonProperty("finalidade")
        String purpose,
        ReserveStatus status,
        @JsonProperty("sala")
        RoomName room
) {
}
