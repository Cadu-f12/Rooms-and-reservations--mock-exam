package prova_web_simulado.controllers;

import jakarta.validation.Valid;
import org.apache.coyote.Response;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import prova_web_simulado.dto.requests.ReserveRequest;
import prova_web_simulado.dto.responses.CancelledReserve;
import prova_web_simulado.dto.responses.ReserveResponse;
import prova_web_simulado.entities.Reserve;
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
        return ResponseEntity.ok(reserveService.createReserve(request));
    }

    @GetMapping
    public ResponseEntity<List<ReserveResponse>> listReserves(
            @RequestParam(required = false) Long salaId,
            @RequestParam(required = false) ReserveStatus status
    ) {
        return ResponseEntity.ok(reserveService.listReserves(salaId, status));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ReserveResponse> getReserve(@PathVariable Long id) {
        return ResponseEntity.ok(reserveService.getReserve(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ReserveResponse> updateReserve(@PathVariable Long id, @Valid @RequestBody ReserveRequest request) {
        return ResponseEntity.ok(reserveService.updateReserve(id, request));
    }

    @PatchMapping("/{id}/cancelamento")
    public ResponseEntity<CancelledReserve> cancelReserve(@PathVariable Long id) {
        return ResponseEntity.ok(reserveService.cancelReserve(id));
    }
}
