package modelo;

import java.io.Serializable;
import java.util.Date;
import javax.persistence.*;

@Entity
public class Mascota implements Serializable {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idMascota;
    private String nombre;
    private String especie;
    private String raza;
    @Temporal(TemporalType.DATE)
    private Date fechaNacimiento;
    private String color;
    
    // Relación: Una Mascota pertenece a un Cliente (Dueño)
    @ManyToOne
    @JoinColumn(name = "FK_ID_CLIENTE")
    private Cliente dueno;
    
    // Relación: Una Mascota tiene un Historial (Uno a Uno)
    @OneToOne(cascade = CascadeType.ALL, orphanRemoval = true)
    @JoinColumn(name = "FK_ID_HISTORIAL")
    private HistorialMascota historial;
    
    // --- Constructores, Getters y Setters --- (Implementación completa)
    public Mascota() {}

    public Integer getIdMascota() { return idMascota; }
    public void setIdMascota(Integer idMascota) { this.idMascota = idMascota; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getEspecie() { return especie; }
    public void setEspecie(String especie) { this.especie = especie; }

    public String getRaza() { return raza; }
    public void setRaza(String raza) { this.raza = raza; }

    public Date getFechaNacimiento() { return fechaNacimiento; }
    public void setFechaNacimiento(Date fechaNacimiento) { this.fechaNacimiento = fechaNacimiento; }

    public String getColor() { return color; }
    public void setColor(String color) { this.color = color; }

    public Cliente getDueno() { return dueno; }
    public void setDueno(Cliente dueno) { this.dueno = dueno; }

    public HistorialMascota getHistorial() { return historial; }
    public void setHistorial(HistorialMascota historial) { this.historial = historial; }
}