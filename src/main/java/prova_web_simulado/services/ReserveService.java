package prova_web_simulado.services;

import org.springframework.stereotype.Service;
import prova_web_simulado.dto.requests.ReserveRequest;
import prova_web_simulado.dto.responses.CancelledReserve;
import prova_web_simulado.dto.responses.ReserveResponse;
import prova_web_simulado.entities.Reserve;
import prova_web_simulado.entities.ReserveStatus;
import prova_web_simulado.entities.Room;
import prova_web_simulado.exceptions.*;
import prova_web_simulado.repostiories.ReserveRepository;
import prova_web_simulado.repostiories.RoomRepository;
import prova_web_simulado.services.mappers.ReserveMapper;

import java.util.ArrayList;
import java.util.List;

@Service
public class ReserveService {

    private final ReserveRepository reserveRepository;
    private final RoomRepository roomRepository;
    private final ReserveMapper mapper;

    public ReserveService(ReserveMapper mapper, RoomRepository roomRepository, ReserveRepository reserveRepository) {
        this.mapper = mapper;
        this.roomRepository = roomRepository;
        this.reserveRepository = reserveRepository;
    }

    public ReserveResponse createReserve(ReserveRequest request) {
        Room room = roomRepository.findById(request.room())
                .orElseThrow(() -> new RoomNotFoundException("Sala nao encontrada"));
        if (!room.getAvailable()) {
            throw new RoomIsNotAvailableException("A sala nao esta disponivel");
        }
        if (request.participantsQuantity() > room.getMaximumCapacity()) {
            throw new RoomMaximumCapacity("Quantidade minima da sala ultrapassada");
        }
        if (!request.startTime().isBefore(request.endTime())) {
            throw new InvalidStartTimeReserveException("Tempo de inicio e fim invalidos");
        }
        // TODO: não poderá existir outra reserva agendada para a mesma sala em horário conflitante;

        Reserve reserve = mapper.toReserve(request, ReserveStatus.SCHEDULED, room);

        reserve = reserveRepository.save(reserve);

        return mapper.toResponse(reserve);
    }

    public List<ReserveResponse> listReserves(Long salaId, ReserveStatus status) {
        List<ReserveResponse> reserveResponses = new ArrayList<>();
        List<Reserve> reserves = new ArrayList<>();

        if (salaId != null && status != null) {
            reserves = reserveRepository.findAllByRoom_IdAndStatus(salaId, status);
        } else if (salaId != null) {
            reserves = reserveRepository.findAllByRoom_Id(salaId);
        } else if (status != null) {
            reserves = reserveRepository.findByStatus(status);
        } else {
            reserves = reserveRepository.findAll();
        }

        return returnReservesList(reserveResponses, reserves);
    }

    public ReserveResponse getReserve(Long id) {
        Reserve reserve = reserveRepository.findById(id)
                .orElseThrow(() -> new ReserveNotFoundException("Reserva nao encontrada"));

        return mapper.toResponse(reserve);
    }

    public ReserveResponse updateReserve(Long id, ReserveRequest request) {
        Reserve reserve = reserveRepository.findById(id)
                .orElseThrow(() -> new ReserveNotFoundException("Reserva nao encontrada"));
        Room room = roomRepository.findById(request.room())
                .orElseThrow(() -> new RoomNotFoundException("Sala nao encontrada"));
        if (!room.getAvailable()) {
            throw new RoomIsNotAvailableException("Sala nao disponivel");
        }
        if (request.participantsQuantity() > room.getMaximumCapacity()) {
            throw new RoomMaximumCapacity("Quantidade de participantes maior que a adequada para a sala");
        }
        if (request.endTime().isBefore(request.startTime())) {
            throw new InvalidStartTimeReserveException("Periodo invalido");
        }
        /*
'        TODO: não poderá haver conflito com outra reserva agendada para a mesma sala;
         TODO: a própria reserva que está sendo atualizada não deverá ser considerada como conflito.
         */

        reserve.setResponsible(request.responsible());
        reserve.setEmail(request.email());
        reserve.setParticipantsQuantity(request.participantsQuantity());
        reserve.setStartTime(request.startTime());
        reserve.setEndTime(request.endTime());
        reserve.setPurpose(request.purpose());
        reserve.setRoom(room);

        return mapper.toResponse(reserveRepository.save(reserve));
    }

    public CancelledReserve cancelReserve(Long id) {
        Reserve reserve = reserveRepository.findById(id)
                .orElseThrow(() -> new ReserveNotFoundException("Reserva nao encontrada"));
        if (reserve.getStatus() == ReserveStatus.COMPLETED) {
            throw new ReserveCompleted("Reserva já terminada");
        }
        if (reserve.getStatus() == ReserveStatus.CANCELLED) {
            throw new ReserveAlreadyCancelled("Reserve já cancelada");
        }

        reserve.setStatus(ReserveStatus.CANCELLED);

        reserveRepository.save(reserve);

        return mapper.toCancelled(reserve);
    }

    private List<ReserveResponse> returnReservesList(
            List<ReserveResponse> reserveResponses,
            List<Reserve> reserves
    ) {
        for (Reserve reserve : reserves) {
            reserveResponses.add(
                    mapper.toResponse(reserve)
            );
        }

        return reserveResponses;
    }
}

