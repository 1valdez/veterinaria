package modelo;

import java.io.Serializable;
import javax.persistence.*;

@Entity
public class Administrador implements Serializable {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idAdministrador;
    private String nombre;
    private String email;
    private String password;
    // 🚨 CAMPO AGREGADO 🚨
    private String userType; 
    
    // --- Constructores, Getters y Setters ---
    public Administrador() {}

    public Integer getIdAdministrador() { return idAdministrador; }
    public void setIdAdministrador(Integer idAdministrador) { this.idAdministrador = idAdministrador; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    // 🚨 Getter y Setter para userType 🚨
    public String getUserType() { return userType; }
    public void setUserType(String userType) { this.userType = userType; }
}