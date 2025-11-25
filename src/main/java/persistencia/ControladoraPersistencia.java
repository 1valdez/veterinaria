package persistencia;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import modelo.*;
import persistencia.exceptions.NonexistentEntityException;

public class ControladoraPersistencia {

    // Instancias de todos los JpaControllers
    private ClienteJpaController clienteJpa = new ClienteJpaController();
    private MascotaJpaController mascotaJpa = new MascotaJpaController();
    private ReservaJpaController reservaJpa = new ReservaJpaController();
    private AdministradorJpaController adminJpa = new AdministradorJpaController();
    private VeterinarioJpaController veterinarioJpa = new VeterinarioJpaController();
    private HistorialMascotaJpaController historialJpa = new HistorialMascotaJpaController();
    private TurnoJpaController turnoJpa = new TurnoJpaController();
    private ProductoJpaController productoJpa = new ProductoJpaController();

    // ========================================================================
    // --- MÉTODOS DE CLIENTE (Usuario / Login) ---
    // ========================================================================
    public void crearCliente(Cliente cliente) throws Exception {
        clienteJpa.create(cliente);
    }

    public Cliente buscarCliente(int id) {
        return clienteJpa.findCliente(id);
    }

    public Cliente buscarClientePorEmail(String email) {
        return clienteJpa.buscarClientePorEmail(email);
    }

    /*
    public void editarReserva(Reserva reserva) throws Exception {
        reservaJpa.edit(reserva);
    }*/
    public List<Cliente> listarClientes() {
        return clienteJpa.findClienteEntities();
    }

    public void editarCliente(Cliente cliente) throws Exception {
        clienteJpa.edit(cliente);
    }

    public void eliminarCliente(int id) throws NonexistentEntityException {
        try {
            clienteJpa.destroy(id);
        } catch (Exception e) {
            System.out.println("Error al eliminar cliente: " + e.getMessage());
        }
    }

    public void borrarCliente(int id) {
        try {
            Cliente cliente = clienteJpa.findCliente(id);

            // 1. Eliminar mascotas asociadas
            if (cliente.getListaMascotas() != null) {
                for (Mascota m : cliente.getListaMascotas()) {
                    mascotaJpa.destroy(m.getIdMascota());
                }
            }

            // 2. Eliminar reservas asociadas si corresponde
            if (cliente.getListaReservas() != null) {
                for (Reserva r : cliente.getListaReservas()) {
                    reservaJpa.destroy(r.getIdReserva());
                }
            }

            // 3. Eliminar cliente
            clienteJpa.destroy(id);

        } catch (Exception e) {
            System.out.println("Error al borrar cliente: " + e.getMessage());
        }
    }

    public Cliente traerCliente(int id) {
        return clienteJpa.findCliente(id);
    }

    public List<Producto> listarProductos() {
        return productoJpa.findProductoEntities();
    }

    public Administrador buscarAdministradorPorEmail(String email) {
        return adminJpa.buscarAdministradorPorEmail(email);
    }

    // ========================================================================
    // --- MÉTODOS DE MASCOTA (Citas y Registro) ---
    // ========================================================================
    public void crearMascota(Mascota mascota) throws Exception {
        mascotaJpa.create(mascota);
    }

    public Mascota buscarMascota(int id) {
        return mascotaJpa.findMascota(id);
    }

    public List<Mascota> listarMascotasPorCliente(int idCliente) {
        return mascotaJpa.findMascotasPorCliente(idCliente);
    }

    public List<Mascota> listarMascotas() {
        return mascotaJpa.findMascotaEntities();
    }

    public void editarMascota(Mascota mascota) throws Exception {
        mascotaJpa.edit(mascota);
    }

    public void eliminarMascota(int id) throws NonexistentEntityException {
        mascotaJpa.destroy(id);
    }

    // ========================================================================
    // --- MÉTODOS DE RESERVA (Citas) ---
    // ========================================================================
    public void crearReserva(Reserva reserva) throws Exception {
        reservaJpa.create(reserva);
    }

    public Reserva buscarReserva(int id) {
        return reservaJpa.findReserva(id);
    }

    public List<Reserva> listarReservas() {
        return reservaJpa.findReservaEntities();
    }

    public boolean verificarDisponibilidad(Date fecha, String hora) {
        return reservaJpa.existeReserva(fecha, hora);
    }

    public void editarReserva(Reserva reserva) throws Exception {
        // ESTE MÉTODO SE USA PARA CONFIRMAR LA CITA
        reservaJpa.edit(reserva);
    }

    public void eliminarReserva(int id) throws NonexistentEntityException {
        reservaJpa.destroy(id);
    }

    public List<String> obtenerHorasReservadasPorFecha(Date fecha) {
        return reservaJpa.obtenerHorasReservadasPorFecha(fecha);
    }

    public List<Reserva> listarReservasPorCliente(int idCliente) {
        return reservaJpa.findReservasPorCliente(idCliente);
    }

    // ========================================================================
    // --- MÉTODOS DE ADMINISTRADOR ---
    // ========================================================================
    public void crearAdministrador(Administrador admin) throws Exception {
        adminJpa.create(admin);
    }

    public Administrador buscarAdministrador(int id) {
        return adminJpa.findAdministrador(id);
    }

    public List<Administrador> listarAdministradores() {
        return adminJpa.findAdministradorEntities();
    }

    public void editarAdministrador(Administrador admin) throws Exception {
        adminJpa.edit(admin);
    }

    public void eliminarAdministrador(int id) throws NonexistentEntityException {
        adminJpa.destroy(id);
    }

    // ========================================================================
    // --- MÉTODOS DE VETERINARIO ---
    // ========================================================================
    public void crearVeterinario(Veterinario vet) throws Exception {
        veterinarioJpa.create(vet);
    }

    public Veterinario buscarVeterinario(int id) {
        return veterinarioJpa.findVeterinario(id);
    }

    public List<Veterinario> listarVeterinarios() {
        return veterinarioJpa.findVeterinarioEntities();
    }

    public void editarVeterinario(Veterinario vet) throws Exception {
        veterinarioJpa.edit(vet);
    }

    public void eliminarVeterinario(int id) throws NonexistentEntityException {
        veterinarioJpa.destroy(id);
    }

    // ========================================================================
    // --- MÉTODOS DE TURNO ---
    // ========================================================================
    public void crearTurno(Turno turno) throws Exception {
        turnoJpa.create(turno);
    }

    public Turno buscarTurno(int id) {
        return turnoJpa.findTurno(id);
    }

    public List<Turno> listarTurnos() {
        return turnoJpa.findTurnoEntities();
    }

    public void editarTurno(Turno turno) throws Exception {
        turnoJpa.edit(turno);
    }

    public void eliminarTurno(int id) throws NonexistentEntityException {
        turnoJpa.destroy(id);
    }

    // ========================================================================
    // --- MÉTODOS DE HISTORIAL MASCOTA ---
    // ========================================================================
    public void crearHistorialMascota(HistorialMascota historial) throws Exception {
        historialJpa.create(historial);
    }

    public HistorialMascota buscarHistorialMascota(int id) {
        return historialJpa.findHistorialMascota(id);
    }

    public List<HistorialMascota> listarHistorialMascota() {
        return historialJpa.findHistorialMascotaEntities();
    }

    public void editarHistorialMascota(HistorialMascota historial) throws Exception {
        historialJpa.edit(historial);
    }

    public void eliminarHistorialMascota(int id) throws NonexistentEntityException {
        historialJpa.destroy(id);
    }

    //------NUEVO-----
    /*
    public List<Veterinario> obtenerVeterinariosOcupados(Date fecha, String hora) {
        List<Reserva> reservas = reservaJpa.findReservasPorFechaYHora(fecha, hora);
        List<Veterinario> ocupados = new ArrayList<>();

        for (Reserva r : reservas) {
            if (r.getVeterinario() != null && !r.getEstado().equalsIgnoreCase("Cancelada")) {
                ocupados.add(r.getVeterinario());
            }
        }
        return ocupados;
    }*/
    public List<Veterinario> findVeterinarioEntities() {
        return veterinarioJpa.findVeterinarioEntities();
    }

    public List<Veterinario> buscarVeterinariosOcupados(Date fecha, String hora) {
        return reservaJpa.buscarVeterinariosOcupados(fecha, hora);
    }

    public boolean estaOcupado(int idVet, Date fecha, String hora) {
        return turnoJpa.estaOcupado(idVet, fecha, hora);
    }

    //PRODUCTOS
    public List<Producto> traerProductos() {
        return productoJpa.findProductoEntities();
    }

    public Producto traerProducto(int id) {
        return productoJpa.findProducto(id);
    }

    public void editarProducto(Producto prod) {
        try {
            productoJpa.edit(prod);
        } catch (Exception e) {
            System.out.println("Error al editar producto: " + e.getMessage());
        }
    }
    
    public void crearProducto(Producto prod) {
        try {
            productoJpa.create(prod);
        } catch (Exception e) {
            System.out.println("Error al crear producto: " + e.getMessage());
        }
    }
    
    public void eliminarProducto(int id) {
        try {
            productoJpa.destroy(id);
        } catch (Exception e) {
            System.out.println("Error al eliminar producto: " + e.getMessage());
        }
    }

}
