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
        @JsonProperty("emailResponsavel")
        String email,
        @NotNull
        @Positive
        @JsonProperty("quantidadeParticipantes")
        Integer participantsQuantity,
        @NotNull
        @JsonProperty("dataHoraInicio")
        LocalDateTime startTime,
        @NotNull
        @JsonProperty("dataHoraFim")
        LocalDateTime endTime,
        @NotNull
        @JsonProperty("finalidade")
        String purpose,
        @NotNull
        @Positive
        @JsonProperty("salaId")
        Long room
) {
}
