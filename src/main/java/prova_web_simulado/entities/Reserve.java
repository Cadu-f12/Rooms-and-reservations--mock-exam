package prova_web_simulado.entities;

import jakarta.persistence.*;
import org.springframework.security.config.annotation.authentication.configuration.GlobalAuthenticationConfigurerAdapter;
import org.springframework.web.bind.annotation.Mapping;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
public class Reserve {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String responsible;

    @Column(nullable = false)
    private String email;

    @Column(name = "participants_quantity", nullable = false)
    private Integer participantsQuantity;

    @Column(name = "start_time", nullable = false)
    private LocalDateTime startTime;

    @Column(name = "end_time", nullable = false)
    private LocalDateTime endTime;

    @Column(nullable = false, length = 128)
    private String purpose;

    @Column(nullable = false)
    private ReserveStatus status;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(nullable = false)
    private Room room;

    public Reserve(Long id, String responsible, String email, Integer participantsQuantity, LocalDateTime startTime, LocalDateTime endTime, String purpose, ReserveStatus status, Room room) {
        this.id = id;
        this.responsible = responsible;
        this.email = email;
        this.participantsQuantity = participantsQuantity;
        this.startTime = startTime;
        this.endTime = endTime;
        this.purpose = purpose;
        this.status = status;
        this.room = room;
    }

    public Reserve() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getResponsible() {
        return responsible;
    }

    public void setResponsible(String responsible) {
        this.responsible = responsible;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public Integer getParticipantsQuantity() {
        return participantsQuantity;
    }

    public void setParticipantsQuantity(Integer participantsQuantity) {
        this.participantsQuantity = participantsQuantity;
    }

    public LocalDateTime getStartTime() {
        return startTime;
    }

    public void setStartTime(LocalDateTime startTime) {
        this.startTime = startTime;
    }

    public LocalDateTime getEndTime() {
        return endTime;
    }

    public void setEndTime(LocalDateTime endTime) {
        this.endTime = endTime;
    }

    public String getPurpose() {
        return purpose;
    }

    public void setPurpose(String purpose) {
        this.purpose = purpose;
    }

    public ReserveStatus getStatus() {
        return status;
    }

    public void setStatus(ReserveStatus status) {
        this.status = status;
    }

    public Room getRoom() {
        return room;
    }

    public void setRoom(Room room) {
        this.room = room;
    }
}
