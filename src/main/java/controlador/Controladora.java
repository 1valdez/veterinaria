package controlador;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Date;
import java.util.List;
import modelo.*;
import persistencia.ControladoraPersistencia;
import persistencia.ReservaJpaController;
import persistencia.VeterinarioJpaController;
import persistencia.exceptions.NonexistentEntityException;

public class Controladora {

    ControladoraPersistencia controlPersis = new ControladoraPersistencia();
    private VeterinarioJpaController veterinarioJpa = new VeterinarioJpaController();
    private ReservaJpaController reservaJpa = new ReservaJpaController();

    // ========================================================================
    // --- 🔑 Autenticación y Citas (Lógica Principal) ---
    // ========================================================================
    /**
     * Valida credenciales del Cliente.
     */
    public Cliente validarCliente(String email, String password) {
        Cliente cliente = controlPersis.buscarClientePorEmail(email);
        if (cliente != null && cliente.getPassword() != null && cliente.getPassword().equals(password)) {
            return cliente;
        }
        return null;
    }

    public List<Mascota> traerMascotasPorCliente(int idCliente) {
        // 1. Busca el objeto Cliente por ID
        Cliente cliente = controlPersis.buscarCliente(idCliente);

        if (cliente != null) {
            // 2. Retorna la lista de mascotas asociada a ese cliente (si tienes la relación mapeada)
            return cliente.getListaMascotas();
        }
        return null; // O una lista vacía
    }

    /*
    public void confirmarReserva(int idReserva) throws Exception {

        // 1. Buscar la reserva (Asumiendo que existe controlPersis.buscarReserva())
        Reserva reserva = controlPersis.buscarReserva(idReserva);

        if (reserva == null) {
            throw new Exception("Reserva ID " + idReserva + " no encontrada.");
        }

        // 2. Aplicar el cambio de estado y otros datos
        reserva.setEstado("Confirmada");
        // Aquí podrías añadir: reserva.setVeterinario(controlPersis.buscarVeterinario(idVet));

        // 3. Persistir el cambio (Asumiendo que existe controlPersis.editarReserva())
        controlPersis.editarReserva(reserva);
    }*/
    public List<Reserva> traerReservasPorCliente(int idCliente) {
        // En este diseño, la Controladora llama a la persistencia para obtener las reservas.
        // Asumiendo que la FK a Cliente está mapeada en Reserva.
        return controlPersis.listarReservasPorCliente(idCliente);
    }

    public Administrador buscarAdministrador(int id) {
        return controlPersis.buscarAdministrador(id);
    }

    public Administrador validarAdministrador(String email, String password) {
        // Asumimos que ControladoraPersistencia tiene un método para buscar Admin por email
        Administrador admin = controlPersis.buscarAdministradorPorEmail(email);

        if (admin != null && admin.getPassword() != null && admin.getPassword().equals(password)) {
            return admin; // Autenticación exitosa
        }
        return null;
    }

    public List<String> obtenerHorasOcupadas(String fechaStr) throws ParseException {
        // La consulta AJAX del JSP siempre manda la fecha como String "yyyy-MM-dd"
        SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");
        Date fecha = dateFormat.parse(fechaStr);

        // Delegamos al método de persistencia
        return controlPersis.obtenerHorasReservadasPorFecha(fecha);
    }

    public Reserva generarCitaConEstado(int idCliente, int idMascota, Date fecha, String hora,
            String tipoCita, String comentarios, String estadoInicial) throws Exception {

        // ... (Validación de disponibilidad) ...
        Cliente cliente = controlPersis.buscarCliente(idCliente);
        Mascota mascota = controlPersis.buscarMascota(idMascota);

        // ... (Validaciones de nulidad) ...
        Reserva nuevaReserva = new Reserva();
        nuevaReserva.setCliente(cliente);
        nuevaReserva.setMascota(mascota);
        nuevaReserva.setFecha(fecha);
        nuevaReserva.setHora(hora);
        nuevaReserva.setTipoCita(tipoCita);
        nuevaReserva.setComentarios(comentarios);
        nuevaReserva.setEstado(estadoInicial); // <-- ESTABLECE ESTADO

        // El ID_VETERINARIO se deja NULL, el Admin lo asignará.
        controlPersis.crearReserva(nuevaReserva);
        return nuevaReserva;
    }

    public List<Producto> obtenerCatalogoProductos() {
        // Lógica de negocio: Por ejemplo, filtrar solo productos con stock > 0
        List<Producto> todosLosProductos = controlPersis.listarProductos();

        // Simplemente devolvemos todos los productos para que la vista los filtre si es necesario
        return todosLosProductos;
    }

    /**
     * Procesa y persiste la reserva tras validar disponibilidad.
     */
    public Reserva generarCita(int idCliente, int idMascota, Date fecha, String hora,
            String tipoCita, String comentarios, int idVeterinario) throws Exception {

        // 1. Opcional: Re-verificar la disponibilidad para el veterinario seleccionado
        // (Esto es bueno si no se confía en el doble envío del POST).
        List<Veterinario> disponibles = listarVeterinariosDisponibles(fecha, hora);
        boolean vetDisponible = disponibles.stream().anyMatch(v -> v.getIdVeterinario() == idVeterinario);

        if (!vetDisponible) {
            throw new Exception("El veterinario ya no está disponible para esa hora.");
        }

        // 2. Buscar objetos
        Cliente cliente = controlPersis.buscarCliente(idCliente);
        Mascota mascota = controlPersis.buscarMascota(idMascota);
        Veterinario veterinario = controlPersis.buscarVeterinario(idVeterinario); // <-- BUSCAR OBJETO VETERINARIO

        if (cliente == null || mascota == null || veterinario == null) {
            throw new Exception("Error al encontrar Cliente, Mascota o Veterinario.");
        }
        Reserva nuevaReserva = new Reserva();
        nuevaReserva.setCliente(cliente);
        nuevaReserva.setMascota(mascota);
        nuevaReserva.setFecha(fecha);
        nuevaReserva.setHora(hora);
        nuevaReserva.setTipoCita(tipoCita);
        nuevaReserva.setComentarios(comentarios);
        nuevaReserva.setEstado("Pendiente");
        nuevaReserva.setVeterinario(veterinario);

        controlPersis.crearReserva(nuevaReserva);
        return nuevaReserva;
    }

    // Nota: El método buscarReserva(id) debe existir en esta Controladora
    public Reserva buscarReserva(int id) {
        return controlPersis.buscarReserva(id);
    }

    /**
     * Registra una nueva mascota y la asigna al dueño.
     */
    public void crearMascota(Mascota mascota, int idCliente) throws Exception {
        Cliente cliente = controlPersis.buscarCliente(idCliente);
        if (cliente == null) {
            throw new Exception("Cliente dueño no existe.");
        }

        mascota.setDueno(cliente);
        controlPersis.crearMascota(mascota);
    }

    // ========================================================================
    // --- 📦 Delegación CRUD y Listados (Para Administración) ---
    // ========================================================================
    // --- CLIENTE ---
    public void crearCliente(Cliente cliente) throws Exception {
        controlPersis.crearCliente(cliente);
    }

    public Cliente buscarCliente(int id) {
        return controlPersis.buscarCliente(id);
    }

    public List<Cliente> listarTodosLosClientes() {
        List<Cliente> clientes = controlPersis.listarClientes();

        if (clientes != null) {
            for (Cliente cli : clientes) {
                // 1. Obtener la lista de mascotas para el cliente actual
                // (Llama a MascotaJpaController.findMascotasPorCliente)
                List<Mascota> mascotas = controlPersis.listarMascotasPorCliente(cli.getIdCliente());

                // 2. 🚨 SOLUCIÓN: Asignar la lista a la colección del cliente.
                // Esto inicializa la colección y permite que el JSP la lea.
                cli.setListaMascotas(mascotas);
            }
        }
        return clientes;
    }

    public void editarCliente(Cliente cliente) throws Exception {
        controlPersis.editarCliente(cliente);
    }

    public void eliminarCliente(int id) throws NonexistentEntityException {
        controlPersis.borrarCliente(id);
    }

    public Cliente traerCliente(int idCliente) {
        return controlPersis.traerCliente(idCliente);
    }

    // --- MASCOTA ---
    public Mascota buscarMascota(int id) {
        return controlPersis.buscarMascota(id);
    }

    public List<Mascota> listarMascotas() {
        return controlPersis.listarMascotas();
    }

    public List<Mascota> obtenerMascotasCliente(int idCliente) {
        return controlPersis.listarMascotasPorCliente(idCliente);
    }

    public void editarMascota(Mascota mascota) throws Exception {
        controlPersis.editarMascota(mascota);
    }

    public void eliminarMascota(int id) throws NonexistentEntityException {
        controlPersis.eliminarMascota(id);
    }

    // --- RESERVA ---
    public List<Reserva> listarTodasLasReservas() {
        return controlPersis.listarReservas();
    }

    public void editarReserva(Reserva reserva) throws Exception {
        controlPersis.editarReserva(reserva);
    }

    public void eliminarReserva(int id) throws NonexistentEntityException {
        controlPersis.eliminarReserva(id);
    }

    // --- VETERINARIO ---
    public void eliminarVeterinario(int id) throws Exception {
        controlPersis.eliminarVeterinario(id);
    }

    public void crearVeterinario(Veterinario vet) throws Exception {
        controlPersis.crearVeterinario(vet);
    }

    public Veterinario buscarVeterinario(int id) {
        return controlPersis.buscarVeterinario(id);
    }

    public List<Veterinario> listarVeterinarios() {
        return controlPersis.listarVeterinarios();
    }

    public void editarVeterinario(Veterinario vet) throws Exception {
        controlPersis.editarVeterinario(vet);
    }

    // --- ADMINISTRADOR ---
    public List<Administrador> listarAdministradores() {
        return controlPersis.listarAdministradores();
    }
    // ... (Crear, editar, eliminar administrador)

    // --- HISTORIAL ---
    public void crearHistorialMascota(HistorialMascota historial) throws Exception {
        controlPersis.crearHistorialMascota(historial);
    }

    public HistorialMascota buscarHistorialMascota(int id) {
        return controlPersis.buscarHistorialMascota(id);
    }

    public List<HistorialMascota> listarHistorialMascota() {
        return controlPersis.listarHistorialMascota();
    }

    // --- TURNO ---
    public void crearTurno(Turno turno) throws Exception {
        controlPersis.crearTurno(turno);
    }

    public List<Turno> listarTurnos() {
        return controlPersis.listarTurnos();
    }

    //-----------------NUEVO------------------
    /*
    public List<Veterinario> listarVeterinariosDisponibles(Date fecha, String hora) {
        List<Veterinario> todos = controlPersis.listarVeterinarios();
        List<Veterinario> ocupados = controlPersis.obtenerVeterinariosOcupados(fecha, hora);

        todos.removeAll(ocupados);

        return todos;
    }*/
    public List<Veterinario> listarVeterinariosDisponibles(Date fecha, String hora) {
        List<Veterinario> todos = controlPersis.listarVeterinarios();
        List<Veterinario> ocupados = controlPersis.buscarVeterinariosOcupados(fecha, hora);

        List<Veterinario> disponibles = new ArrayList<>();

        for (Veterinario v : todos) {
            if (!ocupados.contains(v)) {
                disponibles.add(v);
            }
        }

        return disponibles;
    }

    public List<String> obtenerHorasDisponibles() {
        return Arrays.asList("09:00", "10:00", "11:00", "12:00", "15:00", "16:00", "17:00");
    }

    // Este es el método usado para el botón de Aprobar en el Servlet
    public void confirmarReserva(int idReserva) throws Exception {

        // 1. Buscar la reserva
        Reserva reserva = controlPersis.buscarReserva(idReserva);

        if (reserva == null) {
            throw new Exception("Reserva ID " + idReserva + " no encontrada.");
        }

        // 2. Aplicar el cambio de estado (Confirmada)
        reserva.setEstado("Confirmada");
        // Opcional: Asignar un Veterinario por defecto aquí si quieres
        // reserva.setVeterinario(controlPersis.buscarVeterinario(idVet)); 

        // 3. Persistir el cambio usando el método editarReserva
        controlPersis.editarReserva(reserva);
    }

    //PRODUCTOS
    public List<Producto> traerProductos() {
        return controlPersis.traerProductos();
    }

    public Producto traerProducto(int id) {
        return controlPersis.traerProducto(id);
    }

    public void editarProducto(Producto p) {
        controlPersis.editarProducto(p);
    }

    public void crearProducto(Producto prod) {
        controlPersis.crearProducto(prod);
    }

    public void eliminarProducto(int id) {
        controlPersis.eliminarProducto(id);
    }
}
