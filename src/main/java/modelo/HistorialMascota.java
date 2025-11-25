package modelo;

import java.io.Serializable;
import java.util.Date;
import javax.persistence.*;

@Entity
public class HistorialMascota implements Serializable {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idHistorial;
    @Temporal(TemporalType.DATE)
    private Date fechaUltimaVisita;
    private String diagnostico;
    private String tratamiento;
    
    // Relación
    @OneToOne(mappedBy = "historial")
    private Mascota mascota;
    
    // --- Constructores, Getters y Setters --- (Implementación completa)
    public HistorialMascota() {}

    public Integer getIdHistorial() { return idHistorial; }
    public void setIdHistorial(Integer idHistorial) { this.idHistorial = idHistorial; }

    public Date getFechaUltimaVisita() { return fechaUltimaVisita; }
    public void setFechaUltimaVisita(Date fechaUltimaVisita) { this.fechaUltimaVisita = fechaUltimaVisita; }

    public String getDiagnostico() { return diagnostico; }
    public void setDiagnostico(String diagnostico) { this.diagnostico = diagnostico; }

    public String getTratamiento() { return tratamiento; }
    public void setTratamiento(String tratamiento) { this.tratamiento = tratamiento; }

    public Mascota getMascota() { return mascota; }
    public void setMascota(Mascota mascota) { this.mascota = mascota; }
}