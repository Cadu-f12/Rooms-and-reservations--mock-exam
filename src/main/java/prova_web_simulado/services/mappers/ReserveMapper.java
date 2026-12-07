package prova_web_simulado.services.mappers;

import org.springframework.stereotype.Component;
import prova_web_simulado.dto.requests.ReserveRequest;
import prova_web_simulado.dto.responses.CancelledReserve;
import prova_web_simulado.dto.responses.ReserveResponse;
import prova_web_simulado.dto.responses.RoomName;
import prova_web_simulado.entities.Reserve;
import prova_web_simulado.entities.ReserveStatus;
import prova_web_simulado.entities.Room;

@Component
public class ReserveMapper {

    public ReserveResponse toResponse(Reserve reserve) {
        RoomName room = new RoomName(
                reserve.getRoom().getId(),
                reserve.getRoom().getName(),
                reserve.getRoom().getLocation()
        );

        return new ReserveResponse(
                reserve.getId(),
                reserve.getResponsible(),
                reserve.getEmail(),
                reserve.getParticipantsQuantity(),
                reserve.getStartTime(),
                reserve.getEndTime(),
                reserve.getPurpose(),
                reserve.getStatus(),
                room
        );
    }

    public Reserve toReserve(ReserveRequest request, ReserveStatus status, Room room) {
        return new Reserve(
                null,
                request.responsible(),
                request.email(),
                request.participantsQuantity(),
                request.startTime(),
                request.endTime(),
                request.purpose(),
                status,
                room
        );
    }

    public CancelledReserve toCancelled(Reserve reserve) {
        return new CancelledReserve(
                reserve.getId(),
                reserve.getResponsible(),
                reserve.getStatus()
        );
    }
}
