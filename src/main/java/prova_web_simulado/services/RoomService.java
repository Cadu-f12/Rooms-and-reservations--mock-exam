package prova_web_simulado.services;

import org.springframework.stereotype.Service;
import prova_web_simulado.dto.requests.RoomRequest;
import prova_web_simulado.dto.responses.RoomResponse;
import prova_web_simulado.entities.Room;
import prova_web_simulado.exceptions.RoomNotFoundException;
import prova_web_simulado.repostiories.RoomRepository;
import prova_web_simulado.services.mappers.RoomMapper;

import java.util.ArrayList;
import java.util.List;

@Service
public class RoomService {

    private final RoomRepository roomRepository;
    private final RoomMapper mapper;

    public RoomService(RoomRepository roomRepository, RoomMapper mapper) {
        this.roomRepository = roomRepository;
        this.mapper = mapper;
    }

    public RoomResponse createRoom(RoomRequest request) {
        Room room = mapper.toRoom(request);

        room = roomRepository.save(room);

        return mapper.toResponse(room);
    }

    public List<RoomResponse> listRooms() {
        List<Room> rooms = roomRepository.findAll();
        List<RoomResponse> roomResponses = new ArrayList<>();

        for (Room room : rooms) {
            roomResponses.add(
                    mapper.toResponse(room)
            );
        }

        return roomResponses;
    }

    public RoomResponse getRoom(Long id) {
        Room room = roomRepository.findById(id)
                .orElseThrow(() -> new RoomNotFoundException("Sala nao encontrada"));

        return mapper.toResponse(room);
    }
}
