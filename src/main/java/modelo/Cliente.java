package modelo;

import java.io.Serializable;
import java.util.List;
import javax.persistence.*;

@Entity
public class Cliente implements Serializable {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idCliente;
    
    // Atributos de Registro Faltantes
    private String dni;
    private String nombre;
    private String apellido;
    private String direccion;
    private String telefono;
    private String genero;
    
    // Atributos de Login
    private String email;
    private String password;
    private String userType; // "cliente" o "admin" (solo para referencia de sesión)

    // Relaciones
    @OneToMany(mappedBy = "dueno")
    private List<Mascota> listaMascotas;
    
    @OneToMany(mappedBy = "cliente")
    private List<Reserva> listaReservas;

    // --- Constructores ---
    public Cliente() {}

    public Cliente(Integer idCliente, String dni, String nombre, String apellido, String direccion, String telefono, String genero, String email, String password, String userType) {
        this.idCliente = idCliente;
        this.dni = dni;
        this.nombre = nombre;
        this.apellido = apellido;
        this.direccion = direccion;
        this.telefono = telefono;
        this.genero = genero;
        this.email = email;
        this.password = password;
        this.userType = userType;
    }

    // --- Getters y Setters ---
    public Integer getIdCliente() { return idCliente; }
    public void setIdCliente(Integer idCliente) { this.idCliente = idCliente; }

    public String getDni() { return dni; }
    public void setDni(String dni) { this.dni = dni; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getApellido() { return apellido; }
    public void setApellido(String apellido) { this.apellido = apellido; }

    public String getDireccion() { return direccion; }
    public void setDireccion(String direccion) { this.direccion = direccion; }

    public String getTelefono() { return telefono; }
    public void setTelefono(String telefono) { this.telefono = telefono; }

    public String getGenero() { return genero; }
    public void setGenero(String genero) { this.genero = genero; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    public String getUserType() { return userType; }
    public void setUserType(String userType) { this.userType = userType; }
    
    public List<Mascota> getListaMascotas() { return listaMascotas; }
    public void setListaMascotas(List<Mascota> listaMascotas) { this.listaMascotas = listaMascotas; }

    public List<Reserva> getListaReservas() { return listaReservas; }
    public void setListaReservas(List<Reserva> listaReservas) { this.listaReservas = listaReservas; }

    
    // ... hashCode y equals (omitidos por brevedad) ...
}