package prova_web_simulado.dto.requests;

import jakarta.validation.constraints.NotNull;

public record LoginRequest(
        @NotNull
        String name,
        @NotNull
        String password
) {}
