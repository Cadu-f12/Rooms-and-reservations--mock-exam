package prova_web_simulado.repostiories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import prova_web_simulado.entities.Reserve;
import prova_web_simulado.entities.ReserveStatus;
import prova_web_simulado.entities.Room;

import java.util.List;
import java.util.Optional;

@Repository
public interface ReserveRepository extends JpaRepository<Reserve, Long> {

    @Override
    Optional<Reserve> findById(Long id);

    List<Reserve> findAllByRoom_Id(Long id);

    List<Reserve> findAllByRoom_IdAndStatus(Long id, ReserveStatus status);

    List<Reserve> findByStatus(ReserveStatus status);
}
