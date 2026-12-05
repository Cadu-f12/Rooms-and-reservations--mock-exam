package prova_web_simulado.dto.requests;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.time.LocalDateTime;

public record ReserveRequest(
        @NotNull
        @JsonProperty("responsavel")
        String responsible,
        @NotNull
        @JsonProperty("email_responsavel")
        String email,
        @NotNull
        @Positive
        @JsonProperty("quantidade_participantes")
        Integer participantsQuantity,
        @NotNull
        @JsonProperty("data_hora_inicio")
        LocalDateTime startTime,
        @NotNull
        @JsonProperty("data_hora_fim")
        LocalDateTime endTime,
        @NotNull
        @JsonProperty("finalidade")
        String purpose,
        @NotNull
        @Positive
        @JsonProperty("sala_id")
        Long room
) {
}
