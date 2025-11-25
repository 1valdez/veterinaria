package modelo;

import java.io.Serializable;
import java.util.Date;
import javax.persistence.*;

@Entity
public class Reserva implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idReserva;

    @Temporal(TemporalType.DATE)
    private Date fecha;
    private String hora;
    private String tipoCita;
    private String comentarios;
    private String estado; // Pendiente, Confirmada, Cancelada

    // Relaciones
    @ManyToOne
    @JoinColumn(name = "FK_ID_CLIENTE")
    private Cliente cliente;

    @ManyToOne
    @JoinColumn(name = "FK_ID_MASCOTA")
    private Mascota mascota;

    //NUEVO
    @ManyToOne
    @JoinColumn(name = "FK_ID_VETERINARIO")
    private Veterinario veterinario;
//--------------

    @OneToOne(mappedBy = "reserva")
    private Turno turno;

    // --- Constructores, Getters y Setters --- (Implementación completa)
    public Reserva() {
    }

    public Integer getIdReserva() {
        return idReserva;
    }

    public void setIdReserva(Integer idReserva) {
        this.idReserva = idReserva;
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

    public String getTipoCita() {
        return tipoCita;
    }

    public void setTipoCita(String tipoCita) {
        this.tipoCita = tipoCita;
    }

    public String getComentarios() {
        return comentarios;
    }

    public void setComentarios(String comentarios) {
        this.comentarios = comentarios;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    public Mascota getMascota() {
        return mascota;
    }

    public void setMascota(Mascota mascota) {
        this.mascota = mascota;
    }

    public Turno getTurno() {
        return turno;
    }

    public void setTurno(Turno turno) {
        this.turno = turno;
    }

    public Veterinario getVeterinario() {
        return veterinario;
    }

    public void setVeterinario(Veterinario veterinario) {
        this.veterinario = veterinario;
    }

    
    

}
