package prova_web_simulado.services.mappers;

import org.springframework.stereotype.Component;
import prova_web_simulado.dto.requests.RoomRequest;
import prova_web_simulado.dto.responses.RoomResponse;
import prova_web_simulado.entities.Room;

@Component
public class RoomMapper {

    public Room toRoom(RoomRequest request) {
        return new Room(
                null,
                request.name(),
                request.location(),
                request.maximumCapacity(),
                request.isAvailable()
        );
    }

    public RoomResponse toResponse(Room room) {
        return new RoomResponse(
                room.getId(),
                room.getName(),
                room.getLocation(),
                room.getMaximumCapacity(),
                room.getAvailable()
        );
    }

}
