package prova_web_simulado.controllers;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import prova_web_simulado.dto.requests.ReserveRequest;
import prova_web_simulado.dto.responses.CancelledReserve;
import prova_web_simulado.dto.responses.ReserveResponse;
import prova_web_simulado.entities.ReserveStatus;
import prova_web_simulado.services.ReserveService;

import java.util.List;

@RestController
@RequestMapping("/reservas")
public class ReserveController {

    private final ReserveService reserveService;

    public ReserveController(ReserveService reserveService) {
        this.reserveService = reserveService;
    }

    @PostMapping
    public ResponseEntity<ReserveResponse> createReserve(@Valid @RequestBody ReserveRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body();
    }

    @GetMapping
    public ResponseEntity<List<ReserveResponse>> listReservees(
            @RequestParam(name = "salaId", required = false) Long id,
            @RequestParam(required = false) ReserveStatus status
    ) {
        return ResponseEntity.ok();
    }

    @GetMapping("/{id}")
    public ResponseEntity<ReserveResponse> getReserve() {
        return ResponseEntity.ok();
    }

    @PutMapping("/{id}")
    public ResponseEntity<ReserveResponse> updateReserve(@Valid @RequestBody ReserveRequest request) {
        return ResponseEntity.ok();
    }

    @PatchMapping("/{id}/cancelamento")
    public ResponseEntity<CancelledReserve> cancelReserve() {
        return ResponseEntity.ok();
    }
}
