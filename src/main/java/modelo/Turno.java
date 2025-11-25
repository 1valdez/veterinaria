package modelo;

import java.io.Serializable;
import java.util.Date;
import javax.persistence.*;

@Entity
public class Turno implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idTurno;

    @Temporal(TemporalType.DATE)
    private Date fecha;

    private String hora;

    // Relaciones
    @OneToOne
    @JoinColumn(name = "FK_ID_RESERVA")
    private Reserva reserva;

    @ManyToOne
    @JoinColumn(name = "FK_ID_VETERINARIO")
    private Veterinario veterinario;

    // --- Constructores, Getters y Setters --- (Implementación completa)
    public Turno() {
    }

    public Integer getIdTurno() {
        return idTurno;
    }

    public void setIdTurno(Integer idTurno) {
        this.idTurno = idTurno;
    }

    public Reserva getReserva() {
        return reserva;
    }

    public void setReserva(Reserva reserva) {
        this.reserva = reserva;
    }

    public Veterinario getVeterinario() {
        return veterinario;
    }

    public void setVeterinario(Veterinario veterinario) {
        this.veterinario = veterinario;
    }

    public Date getFecha() {
        return fecha;
    }

    public void setFecha(Date fecha) {
        this.fecha = fecha;
    }

    public String getHora() {
        return hora;
    }

    public void setHora(String hora) {
        this.hora = hora;
    }
    
    
}
